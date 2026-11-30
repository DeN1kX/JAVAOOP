package block_1_5;

public class Gun {
    int bullets;

    Gun(int bullets){
        this.bullets = bullets;
    }
    Gun(){
        bullets = 5;
    }


    void shoot() {
        if(bullets > 0){
            System.out.println("БАХ");
            bullets -= 1;
        }else{
            System.out.println("Клац");
        }
    }
}
