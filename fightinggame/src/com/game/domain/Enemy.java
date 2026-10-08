package com.game.domain;

//抽象类：敌人，继承自 Character
//敌人具有两个扩展属性：技能 skill 和防御姿态 defending
//防御姿态触发时，下次受到的伤害减半，之后自动解除
public class Enemy extends Character {

    //属性
    public String skill;        // 技能名称，例如"剧毒"、"重击"
    public boolean defending;   // 是否正在防御：true 表示下次受伤伤害减半，默认 false

    //构造方法
    //空参：调用父类空参构造，敌人属性使用默认值
    public Enemy() {
        super();
    }

    //有参：创建敌人并初始化所有属性
    //参数 MP 同时作为初始蓝量和最大蓝量（MP == maxMP）
    //参数 name/HP/MP/attack/defense 交给父类 Character 处理，skill 由 Enemy 自己持有
    public Enemy(String name, int HP, int MP, int attack, int defense, String skill) {
        super(name, HP, MP, attack, defense);
        this.skill = skill;
    }

    //重写父类的 takeDamage(int damage)
    //作用：敌人受到伤害时先判断是否处于防御姿态
    //      如果 defending == true，伤害减半（最低保底 1），然后将 defending 置为 false（防御只生效一次）
    //      处理后的伤害再交给父类 Character.takeDamage 完成实际扣血
    @Override
    public int takeDamage(int damage) {
        if (defending) {
            damage = Math.max(damage / 2, 1);
            defending = false;

        }
        return super.takeDamage(damage); // 将处理后的伤害（可能已减半）交给父类 Character 完成实际扣血，返回剩余血量
    }
}
