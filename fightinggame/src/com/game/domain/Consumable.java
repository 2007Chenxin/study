package com.game.domain;

import java.util.ArrayList;
import java.util.Random;

//类：可消耗品类物品（回复类道具），如：桃子、煎蛋、花酿鸡、水煮黑背鲈、白玉汤等
//定义了消耗品共有的属性（名称、回复血量值）和行为（初始化背包、查看背包、使用消耗品、随机获得消耗品）
public class Consumable {
    //为游戏设计可消耗品类物品，如：桃子、煎蛋、花酿鸡、水煮黑背鲈、白玉汤等
    private String name;//回复道具名称
    private int number;//回复血量值

    //人物背包，可存放可消耗品类物品（初始为空，战斗中每回合有几率随机获得）
    //static 修饰：全游戏共用同一份背包，无需创建 Consumable 对象即可直接访问
    public static ArrayList<Consumable> packageList = new ArrayList<Consumable>();

    //构造方法
    //空参：所有属性使用默认值，由调用方按需补充
    public Consumable() {
    }
    //有参：创建消耗品对象并初始化名称和回复血量值
    public Consumable(String name, int number) {
        this.name = name;
        this.number = number;
    }
    //获取道具名称
    public String getName() {
        return name;
    }
    //设置道具名称
    public void setName(String name) {
        this.name = name;
    }
    //获取回复血量值
    public int getNumber() {
        return number;
    }
    //设置回复血量值
    public void setNumber(int number) {
        this.number = number;
    }

    //查看背包：打印背包中所有消耗品的名称和回复血量值
    public static void showPackage() {
        if (packageList.isEmpty()) {
            System.out.println("🎒 背包空空如也，没有可用的消耗品！");
            return;
        }
        System.out.println("🎒 当前背包中的消耗品：");
        for (int i = 0; i < packageList.size(); i++) {
            Consumable c = packageList.get(i);
            System.out.println((i + 1) + "." + c.getName() + "（回复" + c.getNumber() + "点血量）");
            //i+1 表示编号从1开始
        }
    }

    //使用消耗品：根据编号取出物品，使用后从背包移除
    //参数 index 为玩家输入的物品编号（从1开始）
    //返回：该物品回复的血量值；编号无效时返回 -1
    public static int useItem(int index) {
        //校验编号是否在背包范围内
        if (index < 1 || index > packageList.size()) {
            return -1;
        }
        Consumable c = packageList.get(index - 1);//获取指定编号的消耗品对象，玩家输入1，index-1=0，即 0 索引
        int heal = c.getNumber();//获取消耗品的回复血量值
        packageList.remove(index - 1);//从背包中移除该消耗品
        return heal;
    }

    //随机获得一件可消耗品：从5种消耗品中随机挑一件存入背包
    //返回：获得的消耗品对象
    public static Consumable gainRandom() {
        //名称数组和数值数组下标一一对应：桃子10、煎蛋20、花酿鸡30、水煮黑背鲈40、白玉汤50
        String[] names = {"桃子", "煎蛋", "花酿鸡", "水煮黑背鲈", "白玉汤"};
        int[] numbers = {10, 20, 30, 40, 50};
        //随机生成一个下标，取出对应的名称和回复血量值
        Random r = new Random();
        int index = r.nextInt(names.length);
        Consumable c = new Consumable(names[index], numbers[index]);
        //把新获得的消耗品存入背包
        packageList.add(c);
        return c;
    }
}


