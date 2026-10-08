package com.game.domain;

import java.util.ArrayList;

public class Hero extends Character {
    public ArrayList<String> skillList = new ArrayList<>();
    //接入可消耗品类物品
    public ArrayList<Consumable> packageList = new ArrayList<>();
    //空参
    public Hero() {
        super();
        skillList = new ArrayList<>();
    }

    //有参：构造英雄并初始化所有属性
    //参数 MP 同时作为初始蓝量和最大蓝量（MP == maxMP）
    public Hero(String name, int HP, int MP, int attack, int defense) {
        super(name, HP, MP, attack, defense);
        skillList = new ArrayList<>();
    }

    //创建角色工厂方法
    public Hero createHero(String name, int HP, int MP, int attack, int defense) {
        super.name = name;
        super.HP = HP;
        super.maxHP = HP;
        super.MP = MP;
        super.maxMP = MP;
        super.attack = attack;
        super.defense = defense;
        //初始化技能列表
        skillList = new ArrayList<>();
        return this;
    }

    //添加技能
    //参数：技能名称
    //skillList.add(skill);的含义：将技能名称添加到技能列表中
    public void addSkill(String skill) {
        skillList.add(skill);
    }

    //行为：用来遍历技能
    public String showSkill() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < skillList.size(); i++) {
            sb.append(skillList.get(i));
            if (i != skillList.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}
