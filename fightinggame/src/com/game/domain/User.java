package com.game.domain;

import java.util.Random;

public class User {
    //属性：id，用户名，密码，手机号，状态
    private String id;
    private String username;
    private String password;
    private String phone;
    private boolean status;
    //无参构造
    public User() {
        //调用creatId
        id = createId();
        //修改status的值
        status = true;
    }
    //有参构造
    public User(String username, String password) {
        id = createId();
        this.username = username;
        this.password = password;
        status = true;
    }
    //用户无法设置，是自动生成的，格式：game + 5位随机数，例如：game12345
    public String createId() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder("game");//StringBuilder()
        for (int i = 0; i < 5; i++) {
            int num = random.nextInt(10);// 生成一个0-9的随机数
            sb.append(num);
        }
        return sb.toString();
    }
    //get和set方法
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
}
