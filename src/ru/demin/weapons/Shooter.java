package ru.demin.weapons;

public class Shooter {
    private String name;
    private Gun weapon;

    public Shooter(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Gun getWeapon() {
        return weapon;
    }

    public void setWeapon(Gun weapon) {
        this.weapon = weapon;
    }

    public void shoot(){
        if(weapon != null){
            weapon.shoot();
        }else{
            System.out.println("нет оружия ");
        }
    }
}
