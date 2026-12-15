package ru.demin.weapons;

public class Gun extends Weapon {
    private final int maxBullets;

    Gun(int maxBullets) {
        super(0);
        if (maxBullets <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть > 0");
        }
        this.maxBullets = maxBullets;
    }

    @Override
    public void shoot() {
        if (ammo > 0) {
            System.out.print("БАХ! ");
            ammo -= 1;
        } else {
            System.out.print("Клац! ");
        }
    }

    public int getMaxBullets() {
        return maxBullets;
    }

    public int getBullets() {
        return ammo;
    }

    public int reloading(int b) {
        if (b < 0) {
            throw new IllegalArgumentException("отрицательного числа патронов быть не может");
        }
        int empty = maxBullets - ammo;
        if (b <= empty) {
            ammo += b;
            return 0;
        } else {
            ammo = maxBullets;
            return b - empty;
        }
    }

    public boolean isLoaded() {
        return ammo > 0;
    }

    int unloading() {
        int x = ammo;
        ammo = 0;
        return x;
    }
}