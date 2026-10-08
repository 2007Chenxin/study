import com.game.ui.FightingGame;
import com.game.ui.Login;

public class APP {
    public static void main(String[] args) {
        //启动类
        //这个类只负责启动程序，里面不屑任何的业务逻辑
        //登陆注册的页面
        Login l = new Login();
        l.start();
        /*FightingGame fg = new FightingGame();
        fg.startGame("zhangsan");*/

    }
}
