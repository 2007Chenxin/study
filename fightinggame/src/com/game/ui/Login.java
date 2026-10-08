package com.game.ui;

import com.game.domain.User;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Login {
    public void start() {
        ArrayList<User> list = new ArrayList<>();
        System.out.println("游戏的登录注册页面打开了");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("|---------------------------------------------|");
            System.out.println("         \uD83C\uDFAE\uD83C\uDFAE欢迎来到文字格斗游戏\uD83C\uDFAE\uD83C\uDFAE");
            System.out.println("|---------------------------------------------|");
            //添加选择4.忘记密码
            //注册的时候需要输入手机号
            //登录的时候无需输入手机号
            //忘记密码的规则：
            //选择4，进入忘记密码操作
            //输入用户名，查询用户是否存在
            //不存在：提示当前用户不存在，请先注册
            //存在：输入手机号，并验证
            //手机号正确：提示输入新密码
            //密码修改成功后提示密码修改成功
            System.out.println("1.登录 2.注册 3.退出 4.忘记密码");

            String choose = scanner.next();
            switch (choose) {
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> {
                    System.out.println("退出");
                    System.exit(0);
                }
                case "4" -> forgotPassword(list);

                default -> System.out.println("输入有误，请重新输入");
            }
        }
    }

    public void register(ArrayList<User> list) {
        System.out.println("注册");
        User u = new User();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("请输入用户名：");
            String username = scanner.next();

            if (!checklen(3, 16, username)) {
                System.out.println("用户名长度必须在3~16之间");
                continue;
            }
            if (!checkUsername(username)) {
                System.out.println("用户名格式不正确");
                continue;
            }
            if (contain(list, username)) {
                System.out.println("用户名已存在");
                continue;
            }

            u.setUsername(username);
            break;
        }
        while (true) {
            System.out.println("请输入手机号：");
            String phone = scanner.next();
            if (!checklen(11, 11, phone)) {
                System.out.println("手机号长度必须为11位");
                continue;
            }
            if (!phone.startsWith("1")) {
                System.out.println("手机号必须以1开头");
                continue;
            }
            if (!checkPhone(phone)) {
                System.out.println("手机号格式不正确，必须全部为数字");
                continue;
            }
            u.setPhone(phone);
            break;
        }

        while (true) {
            System.out.println("请输入密码：");
            String password1 = scanner.next();
            System.out.println("请再次输入密码：");
            String password2 = scanner.next();

            if (!checklen(3, 8, password1)) {
                System.out.println("密码长度必须在3~8之间");
                continue;
            }
            if (!checkPassword(password1)) {
                System.out.println("密码格式不正确");
                continue;
            }
            if (!password1.equals(password2)) {
                System.out.println("两次输入的密码不一致");
                continue;
            }

            u.setPassword(password1);
            break;
        }
//把用户对象添加到集合中
        list.add(u);
        System.out.println("注册成功");
    }

    public void login(ArrayList<User> list) {
        System.out.println("登录");
        //判断用户是否存在
        //不存在：提示未注册
        //存在：判断是否被封禁
        //被封禁：提示账号被封禁，请联系客服
        //未被封禁：判断验证码
        //验证密码
        //密码错误次数超过3次：提示账号被封禁
        //密码正确：提示登录成功


        //键盘录入用户名
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String username = scanner.next();
        //判断用户是否存在，不存在：提示未注册
        if (!contain(list, username)) {
            System.out.println("用户"+username+"不存在,请先注册");
            //如果用户名不存在，返回上一级菜单
            return;
        }
        //用户存在：被封禁，提示账号被封禁，请联系客服
        int index = findIndex(list, username);
        User u = list.get(index);
        if (!u.isStatus()) {
            System.out.println("账号被封禁，请联系客服");
            return;
        }
        //用户继续录入验证码和密码



        //先生成一个正确的验证码

        //判断密码
        String rightPassword = u.getPassword();
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入密码：");
            String password = scanner.next();
            //每次输入密码都要输入验证码
            while (true) {
                String rightCode = getCode();
                System.out.println("正确的验证码是："+rightCode);
                System.out.println("请输入验证码：");
                String code = scanner.next();
                if(rightCode.equalsIgnoreCase(code)){
                    System.out.println("验证码正确");
                    break;
                }else {
                    System.out.println("验证码错误");
                    //continue的含义是跳过本次循环，进入下一次循环
                    continue;
                }
            }
            //校验密码
            if (password.equals(rightPassword)) {
                System.out.println("密码正确，登陆成功");
                //创建Fighting Game对象,并调用方法启动游戏
                FightingGame fg = new FightingGame();
                fg.startGame(username);
                break;
            } else {
                System.out.println("密码错误，登陆失败");
                //密码有3次机会
                if (i == 2){
                    System.out.println("密码错误次数超过3次，账号被封禁");
                    u.setStatus(false);
                    return;
                }else {
                    System.out.println("密码错误,你还有"+(2-i)+"次机会，请重新输入");
                }
            }
        }
        //循环三次
    }

    //忘记密码：通过用户名+手机号验证身份后重置密码
    public void forgotPassword(ArrayList<User> list) {
        System.out.println("忘记密码");
        Scanner scanner = new Scanner(System.in);

        //1. 输入用户名，查询用户是否存在
        System.out.println("请输入用户名：");
        String username = scanner.next();
        //判断用户是否存在，不存在：提示未注册
        if (!contain(list, username)) {
            System.out.println("当前用户不存在，请先注册");
            return;
        }

        //2. 用户存在，获取该用户
        //findIndex的作用：在集合中去找用户名对应的索引
        int index = findIndex(list, username);
        User u = list.get(index);

        //3. 输入手机号，验证是否与注册时一致
        System.out.println("请输入注册时绑定的手机号：");
        String phone = scanner.next();
        if (!phone.equals(u.getPhone())) {
            System.out.println("手机号不正确，无法重置密码");
            return;
        }

        //4. 手机号正确，输入新密码
        while (true) {
            System.out.println("请输入新密码：");
            String newPassword1 = scanner.next();
            System.out.println("请再次输入新密码：");
            String newPassword2 = scanner.next();

            if (!checklen(3, 8, newPassword1)) {
                System.out.println("密码长度必须在3~8之间");
                continue;
            }
            if (!checkPassword(newPassword1)) {
                System.out.println("密码格式不正确");
                continue;
            }
            if (!newPassword1.equals(newPassword2)) {
                System.out.println("两次输入的密码不一致");
                continue;
            }

            u.setPassword(newPassword1);
            System.out.println("密码修改成功");
            return;
        }
    }

    //作用：在集合中去找用户名对应的索引
    public int findIndex(ArrayList<User> list, String username){
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            if (u.getUsername().equals(username)) {
                return i;
            }
        }
        return -1;
    }

//统计字符串中字母、数字和特殊字符的个数
    public int[] getcount(String UserInfo) {
        int charCount = 0;
        int numCount = 0;
        int otherCount = 0;
        for (int i = 0; i < UserInfo.length(); i++) {
            char c = UserInfo.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                charCount++;
            } else if (c >= '0' && c <= '9') {
                numCount++;
            } else {
                otherCount++;
            }
        }
        return new int[]{charCount, numCount, otherCount};
    }
//判断用户是否存在
    public boolean contain(ArrayList<User> list, String username) {
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            if (u.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkUsername(String username) {
        //int[] counts的含义：counts[0]表示字母个数，counts[1]表示数字个数，counts[2]表示特殊字符个数
        int[] counts = getcount(username);
        return counts[0] > 0 && counts[1] >= 0 && counts[2] == 0;
    }
    //检查手机号格式
    public boolean checkPhone(String phone) {
        int[] counts = getcount(phone);
        //手机号必须全部为数字，且长度为11位
        return counts[0] == 0 && counts[1] == 11 && counts[2] == 0;
    }
    //检查密码格式
    public boolean checkPassword(String password) {
        int[] counts = getcount(password);
        //
        return counts[0] > 0 && counts[1] >= 0 && counts[2] == 0;
    }

    public boolean checklen(int min, int max, String str) {
        if (str.length() < min || str.length() > max) {
            return false;
        }
        return true;
    }

    //生成验证码

    // 生成4位验证码，由3位大写或小写字母和1位数字组成，同一个字母可以重复
    //,数字只能有1个，数字可以出现在任何位置
    //如：A1qw,sr3c,6tee，waz1
    public static String getCode() {
        ArrayList<Character> code = new ArrayList<>();
        //先将大写字母和小写字母添加到code中
        for (int i = 0; i < 26; i++) {
            code.add((char) (i + 'A'));
            code.add((char) (i + 'a'));
        }
        //从集合中随机取3个字母
        StringBuilder sb = new StringBuilder();
        Random r = new Random();
        for (int i = 0; i < 3; i++) {
            //获取随机索引
            int index = r.nextInt(code.size());
            char c = code.get(index);
            code.remove(index);
            sb.append(c);

        }
        //生成一个随机数
        //使用sb.append()方法将数字添加到验证码中
        sb.append(r.nextInt(10));
        //数字的位置
        //数字的位置可以是任意位置，所以需要将sb中的字符进行随机排序
        //先把sb中的字符转换成char数组，调用toCharArray()方法
        char[] arr = sb.toString().toCharArray();
        //把最大索引上的数据和随机索引上的数据进行交换
        int i = r.nextInt(arr.length);
        char temp = arr[arr.length - 1];
        arr[arr.length - 1] = arr[i];
        arr[i] = temp;
        //把char数组转换成字符串
        return new String(arr);
    }
}
