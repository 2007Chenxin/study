import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 飞行的小鸟（Flappy Bird）—— Java Swing 实现
 *
 * <p>这是一个使用 Java Swing 编写的经典 Flappy Bird 小游戏。
 * 整个游戏只用一个面板（JPanel）完成，通过 javax.swing.Timer 驱动游戏主循环，
 * 所有画面均使用 Graphics2D 手工绘制，不依赖任何外部图片资源。</p>
 *
 * <h2>操作说明</h2>
 * <ul>
 *   <li>空格键 / 上方向键 / 鼠标点击：扇动翅膀，小鸟向上飞</li>
 *   <li>Ctrl + R：重新开始游戏（单独按 R 无效）</li>
 *   <li>游戏结束后，空格键无效，只能按 Ctrl+R 重启</li>
 * </ul>
 *
 * <h2>游戏规则</h2>
 * <ul>
 *   <li>小鸟受重力持续下落，按键后获得向上的瞬时速度</li>
 *   <li>穿过一对上下管道得 1 分，碰到管道或落地则游戏结束</li>
 *   <li>自动记录历史最高分（仅在本次运行期间有效）</li>
 * </ul>
 *
 * <h2>实现结构</h2>
 * <ul>
 *   <li>{@link #update()} —— 游戏逻辑：物理模拟、管道移动、计分、碰撞检测</li>
 *   <li>{@link #paintComponent(Graphics)} —— 游戏渲染：背景、管道、地面、小鸟、UI</li>
 *   <li>{@link Pipe} —— 内部类，描述一对管道（上管 + 下管 + 中间间隙）</li>
 * </ul>
 */
public class FlappyBird extends JPanel implements ActionListener {

    // ============================================================
    // 游戏常量（调整这些值可以改变游戏手感与难度）
    // ============================================================

    /** 游戏窗口宽度（像素） */
    private static final int WIDTH = 480;

    /** 游戏窗口高度（像素） */
    private static final int HEIGHT = 720;

    /** 游戏主循环的刷新间隔（毫秒）。16ms ≈ 每秒 60 帧 */
    private static final int DELAY = 16;

    /** 底部地面区域的高度（像素）。小鸟落到地面即游戏结束 */
    private static final int GROUND_HEIGHT = 90;

    /** 重力加速度（像素/帧²）。每帧叠加到小鸟垂直速度上，值越大小鸟掉得越快 */
    private static final double GRAVITY = 0.45;

    /** 起跳瞬时速度（像素/帧）。负值表示向上，绝对值越大跳得越高 */
    private static final double JUMP_VELOCITY = -8.2;

    /** 管道的宽度（像素） */
    private static final int PIPE_WIDTH = 70;

    /** 上下管道之间间隙的高度（像素）。值越小难度越高 */
    private static final int PIPE_GAP = 175;

    /** 相邻两组管道之间的水平间距（像素）。值越小管道越密集 */
    private static final int PIPE_SPACING = 230;

    /** 管道向左移动的速度（像素/帧）。值越大游戏节奏越快 */
    private static final double PIPE_SPEED = 2.6;

    // ============================================================
    // 游戏状态机
    // ============================================================

    /**
     * 游戏的三种状态：
     * <ul>
     *   <li>{@code READY}   —— 准备界面，小鸟做悬浮动画，等待玩家首次操作</li>
     *   <li>{@code PLAYING} —— 游戏进行中，物理模拟与碰撞检测生效</li>
     *   <li>{@code OVER}    —— 游戏结束，画面定格并显示结算面板</li>
     * </ul>
     */
    enum State { READY, PLAYING, OVER }

    // ============================================================
    // 游戏运行数据
    // ============================================================

    /** 当前游戏状态，初始为准备状态 */
    private State state = State.READY;

    /** 小鸟中心的纵坐标（像素），用 double 保证运动平滑 */
    private double birdY;

    /** 小鸟当前的垂直速度（像素/帧），正值下落、负值上升 */
    private double birdVelocity;

    /** 小鸟中心的横坐标（像素）。小鸟水平位置固定，视觉上靠管道移动产生飞行感 */
    private final int birdX = WIDTH / 4;

    /** 当前得分（穿过的管道数量） */
    private int score = 0;

    /** 历史最高分 */
    private int best = 0;

    /** 屏幕上所有管道，按从左到右的顺序存放 */
    private final List<Pipe> pipes = new ArrayList<>();

    /** 随机数生成器，用于随机生成管道间隙的位置 */
    private final Random random = new Random();

    /** 地面草地条纹的水平滚动偏移量，用于制造地面移动的动画效果 */
    private double groundOffset = 0;

    /** 自游戏开始以来经过的总帧数，用于驱动悬浮动画、云朵飘动等周期效果 */
    private int frames = 0;

    /**
     * Swing 定时器，即游戏主循环的驱动器。
     * 每隔 {@link #DELAY} 毫秒触发一次 {@link #actionPerformed}，
     * 完成"逻辑更新 + 画面重绘"的一个循环。
     */
    private final Timer timer = new Timer(DELAY, this);

    // ============================================================
    // 构造与输入处理
    // ============================================================

    /**
     * 构造游戏面板：设置尺寸、背景色，注册键盘与鼠标监听，并启动主循环定时器。
     */
    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        // JPanel 默认不获取键盘焦点，必须设置才能接收键盘事件
        setFocusable(true);
        setBackground(new Color(0x70, 0xC5, 0xCE));

        // 键盘控制：空格 / 上方向键 = 飞行；Ctrl+R = 重新开始
        addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_UP) {
                    flap();
                } else if (e.getKeyCode() == KeyEvent.VK_R
                        && (e.getModifiersEx() & InputEvent.CTRL_DOWN_MASK) != 0) {
                    // 必须同时按住 Ctrl 键才允许重启，避免误触 R 键
                    reset();
                }
            }
        });

        // 鼠标控制：点击面板任意位置 = 飞行（与空格等效）
        addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { flap(); }
        });

        // 启动主循环
        timer.start();
    }

    // ============================================================
    // 游戏操作
    // ============================================================

    /**
     * 扇动翅膀。
     * <ul>
     *   <li>READY 状态：首次操作，切换到 PLAYING 状态并给小鸟一个向上的初速度</li>
     *   <li>PLAYING 状态：将垂直速度重置为起跳速度（抵消当前下落速度）</li>
     *   <li>OVER 状态：忽略输入，防止空格误触重启（只能用 Ctrl+R 重新开始）</li>
     * </ul>
     */
    private void flap() {
        switch (state) {
            case READY -> { state = State.PLAYING; birdVelocity = JUMP_VELOCITY; }
            case PLAYING -> birdVelocity = JUMP_VELOCITY;
            case OVER -> { /* 游戏结束后空格无效 */ }
        }
    }

    /**
     * 重置游戏到初始状态：清空管道、分数归零、小鸟回到屏幕中央，
     * 状态切换为 READY，等待玩家再次开始。
     */
    private void reset() {
        state = State.READY;
        birdY = HEIGHT / 2.0;// 小鸟回到屏幕中央
        birdVelocity = 0;// 重置垂直速度
        score = 0;
        pipes.clear();
        frames = 0;
    }

    // ============================================================
    // 游戏主循环（由 Timer 驱动）
    // ============================================================

    /**
     * 定时器回调，游戏主循环的每一帧都会执行：
     * 先更新游戏逻辑，再触发界面重绘。
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        update();
        repaint();
    }

    /**
     * 每帧的游戏逻辑更新，负责：
     * <ol>
     *   <li>滚动地面条纹、累加帧计数</li>
     *   <li>READY 状态：让小鸟做上下悬浮动画后返回</li>
     *   <li>PLAYING 状态：物理模拟（重力 + 位移）</li>
     *   <li>生成新管道、移动旧管道、穿越计分、移除出屏管道</li>
     *   <li>碰撞检测（触地或撞管则游戏结束）</li>
     * </ol>
     */
    private void update() {
        // 地面条纹以与管道相同的速度滚动，增强速度感；24 是条纹周期
        groundOffset = (groundOffset + PIPE_SPEED) % 24;
        frames++;

        // 准备状态：小鸟用正弦函数做上下悬浮的待机动画
        if (state == State.READY) {
            birdY = HEIGHT / 2.0 + Math.sin(frames / 15.0) * 12;
            return;
        }
        // 结束状态：画面定格，不再更新逻辑
        if (state == State.OVER) return;

        // ---------- 小鸟物理：速度累加重力，位置累加速度 ----------
        birdVelocity += GRAVITY;
        birdY += birdVelocity;
        // 顶到屏幕上边缘时不再向上飞，但保留下落能力
        if (birdY < 0) { birdY = 0; birdVelocity = 0; }

        // ---------- 管道生成：当最右侧管道与屏幕右缘的距离达到间距时，补充新管道 ----------
        if (pipes.isEmpty() || WIDTH - pipes.get(pipes.size() - 1).x >= PIPE_SPACING) {
            pipes.add(new Pipe());
        }

        // ---------- 管道移动与计分 ----------
        for (Pipe p : pipes) {
            p.x -= PIPE_SPEED;
            // 管道右缘越过小鸟横坐标 → 小鸟成功穿过，得分 +1
            if (!p.passed && p.x + PIPE_WIDTH < birdX) {
                p.passed = true;
                score++;
                best = Math.max(best, score);
            }
        }
        // 完全移出屏幕左缘的管道直接删除，避免列表无限增长
        if (!pipes.isEmpty() && pipes.get(0).x + PIPE_WIDTH < 0) {
            pipes.remove(0);
        }

        // ---------- 碰撞检测：用 30x30 的矩形近似小鸟的碰撞盒 ----------
        Rectangle birdBox = new Rectangle(birdX - 15, (int) birdY - 15, 30, 30);

        // 1) 触地判定：小鸟下缘到达地面顶部
        if (birdY + 15 >= HEIGHT - GROUND_HEIGHT) {
            gameOver();
            return;
        }

        // 2) 撞管判定：分别检查上管道和下管道矩形是否与小鸟相交
        for (Pipe p : pipes) {
            Rectangle top = new Rectangle(p.x, 0, PIPE_WIDTH, p.gapY - PIPE_GAP / 2);
            Rectangle bottom = new Rectangle(p.x, p.gapY + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT);
            if (birdBox.intersects(top) || birdBox.intersects(bottom)) {
                gameOver();
                return;
            }
        }
    }

    /** 切换为游戏结束状态，并刷新历史最高分。 */
    private void gameOver() {
        state = State.OVER;
        best = Math.max(best, score);
    }

    // ============================================================
    // 画面绘制
    // ============================================================

    /**
     * Swing 重绘入口。按"由远及近"的顺序分层绘制：
     * 背景 → 管道 → 地面 → 小鸟 → UI 文字。
     * 开启抗锯齿让图形边缘更平滑。
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawBackground(g2);
        drawPipes(g2);
        drawGround(g2);
        drawBird(g2);
        drawUI(g2);
    }

    /**
     * 绘制背景：纯色天空、缓慢漂移的白云、以及地面上方的远景楼房剪影。
     * 云朵利用帧数取模实现无限循环漂移。
     */
    private void drawBackground(Graphics2D g2) {
        // 天空
        g2.setColor(new Color(0x70, 0xC5, 0xCE));
        g2.fillRect(0, 0, WIDTH, HEIGHT);

        // 云朵：每朵由两个叠加的椭圆组成；速度约为管道的 1/8，营造视差效果
        g2.setColor(new Color(255, 255, 255, 160));
        for (int i = 0; i < 4; i++) {
            int cx = (i * 150 + 60 - (int) (frames * 0.3) % (WIDTH + 200) + WIDTH + 200) % (WIDTH + 200) - 100;
            int cy = 90 + i * 55;
            g2.fillOval(cx, cy, 70, 28);
            g2.fillOval(cx + 18, cy - 14, 44, 30);
        }

        // 远处楼房剪影：颜色略深于天空，制造层次感
        g2.setColor(new Color(0x5E, 0xC1, 0xC8));
        for (int i = 0; i < 8; i++) {
            int bw = 70, bh = 60 + (i % 3) * 35;
            g2.fillRect(i * bw - 20, HEIGHT - GROUND_HEIGHT - bh, bw - 12, bh);
        }
    }

    /**
     * 绘制所有管道。每对管道拆成上、下两个独立的矩形管道分别绘制。
     */
    private void drawPipes(Graphics2D g2) {
        for (Pipe p : pipes) {
            int topH = p.gapY - PIPE_GAP / 2;                       // 上管道高度
            int botY = p.gapY + PIPE_GAP / 2;                       // 下管道顶部坐标
            drawPipe(g2, p.x, 0, PIPE_WIDTH, topH, true);           // 上管道
            drawPipe(g2, p.x, botY, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - botY, false); // 下管道
        }
    }

    /**
     * 绘制单根管道：主体 + 左侧高光条 + 外轮廓 + 加宽的管口（帽子）。
     *
     * @param x     管道左上角横坐标
     * @param y     管道左上角纵坐标
     * @param w     管道宽度
     * @param h     管道高度
     * @param isTop 是否为上管道（管口朝下）；false 表示下管道（管口朝上）
     */
    private void drawPipe(Graphics2D g2, int x, int y, int w, int h, boolean isTop) {
        // 管道主体
        g2.setColor(new Color(0x73, 0xBF, 0x2E));
        g2.fillRect(x, y, w, h);
        // 高光和边缘，增加立体感
        g2.setColor(new Color(0x9B, 0xE0, 0x60));
        g2.fillRect(x + 6, y, 10, h);
        g2.setColor(new Color(0x4E, 0x8F, 0x1E));
        g2.drawRect(x, y, w, h);
        // 管口：比管身宽 10px、高 26px，位于上管道的底部或下管道的顶部
        int capH = 26, capW = w + 10;
        int capY = isTop ? y + h - capH : y;
        g2.setColor(new Color(0x73, 0xBF, 0x2E));
        g2.fillRect(x - 5, capY, capW, capH);
        g2.setColor(new Color(0x4E, 0x8F, 0x1E));
        g2.drawRect(x - 5, capY, capW, capH);
    }

    /**
     * 绘制地面：土黄色底 + 顶部草地层，草地上的深色条纹随
     * {@link #groundOffset} 滚动，模拟小鸟向前飞行的地面移动效果。
     */
    private void drawGround(Graphics2D g2) {
        int gy = HEIGHT - GROUND_HEIGHT; // 地面顶部纵坐标
        g2.setColor(new Color(0xDE, 0xD8, 0x9D));
        g2.fillRect(0, gy, WIDTH, GROUND_HEIGHT);

        // 草地条纹：亮绿底 + 深绿竖条，竖条按 24px 周期循环滚动
        g2.setColor(new Color(0x8F, 0xD4, 0x58));
        g2.fillRect(0, gy, WIDTH, 14);
        g2.setColor(new Color(0x7A, 0xC0, 0x45));
        for (int x = (int) -groundOffset; x < WIDTH; x += 24) {
            g2.fillRect(x, gy, 12, 14);
        }
        // 草地与土层之间的分隔线
        g2.setColor(new Color(0xC9, 0xC0, 0x83));
        g2.fillRect(0, gy + 14, WIDTH, 3);
    }

    /**
     * 绘制小鸟。先平移坐标系到小鸟位置，以小鸟中心为原点绘制各部件：
     * 椭圆身体、翅膀、眼睛和三角形嘴。绘制完毕后还原坐标系。
     * 翅膀根据垂直速度切换上下两个位置，形成扇动效果。
     */
    private void drawBird(Graphics2D g2) {
        g2.translate(birdX, birdY);

        // 身体（略微压扁的椭圆）
        g2.setColor(new Color(0xFD, 0xD8, 0x35));
        g2.fillOval(-15, -15, 30, 28);
        g2.setColor(new Color(0xE8, 0xB2, 0x0E));
        g2.drawOval(-15, -15, 30, 28);

        // 翅膀：上升时在上位、下落时在下位
        int wingY = (birdVelocity < 0) ? -6 : 2;
        g2.setColor(new Color(0xF8, 0xE7, 0x8A));
        g2.fillOval(-14, wingY, 16, 10);
        g2.setColor(new Color(0xE8, 0xB2, 0x0E));
        g2.drawOval(-14, wingY, 16, 10);

        // 眼睛（白底黑瞳）
        g2.setColor(Color.WHITE);
        g2.fillOval(4, -10, 10, 10);
        g2.setColor(Color.BLACK);
        g2.fillOval(8, -8, 4, 5);

        // 嘴（朝右的三角形）
        g2.setColor(new Color(0xF5, 0x7C, 0x20));
        Polygon beak = new Polygon(new int[]{12, 24, 12}, new int[]{-2, 3, 7}, 3);
        g2.fillPolygon(beak);

        g2.translate(-birdX, -birdY);
    }

    /**
     * 绘制界面文字，根据游戏状态显示不同内容：
     * <ul>
     *   <li>READY / PLAYING：顶部居中显示当前得分</li>
     *   <li>READY：额外显示标题、操作提示和最高分</li>
     *   <li>OVER：叠加半透明黑色遮罩，显示结算面板（得分、最高分、重启提示）</li>
     * </ul>
     */
    private void drawUI(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 44));
        if (state != State.OVER) {
            String s = String.valueOf(score);
            g2.drawString(s, centerX(g2, s), 90);
        }

        if (state == State.READY) {
            g2.setFont(new Font("SansSerif", Font.BOLD, 32));
            drawCentered(g2, "飞行的小鸟", HEIGHT / 2 - 110);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
            drawCentered(g2, "按 空格 或 鼠标点击 起飞", HEIGHT / 2 - 70);
            drawCentered(g2, "最高分: " + best, HEIGHT / 2 - 42);
        }

        if (state == State.OVER) {
            // 半透明遮罩，突出结算文字
            g2.setColor(new Color(0, 0, 0, 100));
            g2.fillRect(0, 0, WIDTH, HEIGHT);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 40));
            drawCentered(g2, "游戏结束", HEIGHT / 2 - 80);
            g2.setFont(new Font("SansSerif", Font.BOLD, 26));
            drawCentered(g2, "得分: " + score, HEIGHT / 2 - 20);
            drawCentered(g2, "最高分: " + best, HEIGHT / 2 + 20);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
            drawCentered(g2, "按 Ctrl+R 重新开始", HEIGHT / 2 + 70);
        }
    }

    /** 在给定纵坐标处绘制水平居中的文字。 */
    private void drawCentered(Graphics2D g2, String text, int y) {
        g2.drawString(text, centerX(g2, text), y);
    }

    /**
     * 计算文字水平居中时的起始横坐标。
     *
     * @param g2   绘图上下文（用于获取当前字体的度量信息）
     * @param text 要绘制的文本
     * @return 使文本居中的 x 坐标
     */
    private int centerX(Graphics2D g2, String text) {
        FontMetrics fm = g2.getFontMetrics();
        return (WIDTH - fm.stringWidth(text)) / 2;
    }

    // ============================================================
    // 管道内部类
    // ============================================================

    /**
     * 一对管道（上管 + 下管）的数据描述。
     * 只需记录管道的横坐标和间隙中心纵坐标，其余尺寸由常量决定。
     */
    private class Pipe {
        /** 管道左缘横坐标，初始位于屏幕右缘之外 */
        int x = WIDTH;

        /** 上下管道间隙的中心纵坐标（随机生成） */
        int gapY;

        /** 小鸟是否已穿过该管道（防止重复计分） */
        boolean passed;

        /**
         * 构造一根新管道：在上下留出安全边距的前提下，
         * 随机确定间隙中心的纵坐标，保证间隙不会贴到地面或屏幕顶部。
         */
        Pipe() {
            int margin = 80; // 上下预留的最小边距
            gapY = random.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP - margin * 2) + margin + PIPE_GAP / 2;
        }
    }

    // ============================================================
    // 程序入口
    // ============================================================

    /**
     * 程序入口：在 Swing 事件调度线程（EDT）中创建并显示游戏窗口，
     * 保证界面操作的线程安全。
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("飞行的小鸟 Flappy Bird");
            FlappyBird game = new FlappyBird();
            frame.add(game);
            frame.pack();                    // 按面板首选尺寸自适应窗口大小
            frame.setLocationRelativeTo(null); // 窗口居中显示
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);       // 禁止拉伸窗口，避免画面变形
            frame.setVisible(true);
        });
    }
}
