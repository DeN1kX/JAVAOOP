package block_2_1;

public class Gun {
    private int bullets;
    private final int maxBullets;

    Gun(int maxBullets){
        if(maxBullets <= 0){
            throw new IllegalArgumentException("Вместимость должна быть > 0");
        }
        this.maxBullets = maxBullets;
        this.bullets = 0;

    }



    public void shoot() {
        if(bullets > 0){
            System.out.print("БАХ! ");
            bullets -= 1;
        }else{
            System.out.print("Клац! ");
        }
    }

    public int getMaxBullets() {
        return maxBullets;
    }

    public int getBullets() {
        return bullets;
    }

    public int reloading(int b){
        if(b < 0){
            throw new IllegalArgumentException("отрицательного числа патронов быть не может");
        }int empty = maxBullets - bullets;
        if(b <= empty){
            bullets += b;
            return 0;
        }else{
            bullets = maxBullets;
            return b - empty;
        }
    }

    public boolean isLoaded(){
        return bullets > 0;
    }

    int unloading(){
        int x = bullets;
        bullets = 0;
        return x;
    }
}
