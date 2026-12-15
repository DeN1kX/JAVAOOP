package block_2_1;

public class Automatic extends Gun{
    final int firingRate;

    Automatic(){
        super(30);
        firingRate = 30;
    }
    Automatic(int maxBullets){
        super(maxBullets);
        if(maxBullets <= 1){
            throw new IllegalArgumentException();
        }
        firingRate = getMaxBullets()/2;
    }
    Automatic(int maxBullets, int firingRate){
        super(maxBullets);
        if (firingRate <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть > 0");
        }
        this.firingRate = firingRate;
    }

    @Override
    public void shoot(){
        for(int i = 0; i < firingRate; i ++){
            super.shoot();
        }
    }

    public void shoot(int second){
        if (second < 0){
            throw new IllegalArgumentException();
        }
        int totalShots;
        totalShots = second * firingRate;
        for(int i = 0; i < totalShots; i++){
            super.shoot();
        }
    }
}
