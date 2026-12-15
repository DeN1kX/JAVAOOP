package block_2_2;

public class Gun extends Weapon {
    private final int maxBullets;

    Gun(int maxBullets){
        super(0);
        if(maxBullets <= 0){
            throw new IllegalArgumentException("Вместимость должна быть > 0");
        }
        this.maxBullets = maxBullets;

    }



    void shoot() {
        if(ammo() > 0){
            getAmmo();
            System.out.print("БАХ! ");
        }else{
            System.out.print("Клац! ");
        }
    }

    public int getMaxBullets() {
        return maxBullets;
    }

    public int getBullets() {
        return ammo();
    }

    int reloading(int b){
        if(b < 0){
            throw new IllegalArgumentException("отрицательного числа патронов быть не может");
        }int empty = maxBullets - ammo();
        if(b <= empty){
            load(ammo() + b);
            return 0;
        }else{
            load(maxBullets);
            return b - empty;
        }
    }

    public boolean isLoaded(){
        return ammo() > 0;
    }

    int unloading(){
        int x = ammo();
        while (ammo()>0){
            getAmmo();
        }
        return x;
    }
}
