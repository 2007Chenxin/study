package com.game.domain;

//抽象类：角色，是所有游戏角色（英雄、敌人）的父类
//定义了角色共有的属性（名称、血量、攻防等）和行为（受击、回血、展示）
public abstract class Character {

    //属性
    public String name;     // 名称
    public int HP;          // 当前血量
    public int maxHP;       // 最大血量（HP 恢复时不会超过此值）
    public int attack;      // 攻击力
    public int defense;     // 防御力
    public int MP;          // 当前蓝量
    public int maxMP;       // 最大蓝量（MP 恢复时不会超过此值）

    //构造方法
    //空参：所有属性使用默认值，由子类在需要时补充初始化
    public Character() {
    }

    //有参：创建角色并初始化所有属性
    //注意：刚创建时 HP == maxHP，角色满血
    //添加蓝条属性，初始值MP等于maxHP
    public Character(String name, int HP, int MP, int attack, int defense) {
        this.name = name;
        this.HP = HP;
        this.maxHP = HP;
        this.MP = MP;
        this.maxMP = MP;
        this.attack = attack;
        this.defense = defense;
    }

    //判断角色是否存活
    //返回 true 表示 HP > 0，false 表示已死亡
    public boolean isAlive() {
        return HP > 0;
    }

    //恢复血量
    //参数 amount 为要恢复的血量值
    //注意：恢复后 HP 不会超过 maxHP
    public void heal(int amount) {
        HP += amount;
        if (HP > maxHP) {
            HP = maxHP;
        }
    }

    //恢复蓝量
    //参数 amount 为要恢复的蓝量值
    //注意：恢复后 MP 不会超过 maxMP
    public void recoverMP(int amount) {
        MP += amount;
        if (MP > maxMP) {
            MP = maxMP;
        }
    }

    //消耗蓝量
    //参数 cost 为要消耗的蓝量值
    //返回：true 表示蓝量足够已成功扣除，false 表示蓝量不足无法释放
    public boolean spendMP(int cost) {
        if (MP < cost) {
            return false;
        }
        MP -= cost;
        return true;
    }



    //受到伤害
    //参数 damage 为受到的伤害值
    //作用：HP 扣减 damage，最低为 0（不会出现负数血量）
    //返回：扣血后的剩余血量
    public int takeDamage(int damage) {
        HP -= damage;
        if (HP < 0) {
            HP = 0;
        }
        return HP;
    }

    //展示角色的所有属性信息（名称、血量、蓝量、攻击力、防御力）
    public String show() {
        return "名称：" + name + "\t血量：" + HP + "/" + maxHP + "\t蓝量：" + MP + "/" + maxMP + "\t攻击力：" + attack + "\t防御力：" + defense;
    }

    //空方法，预留扩展用
    //参数 target 为目标角色，子类可按需重写实现"对目标造成伤害"等逻辑
    public void takeDamage(Character target) {
    }
}
