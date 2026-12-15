package block_2_3;

import java.util.Random;

public class Cuckoo extends Bird {
    @Override
    public void sing() {
        Random rnd = new Random();
        int x = rnd.nextInt(10) + 1;

        for(int i = 0; i < x; i ++){
            System.out.println("ку  ку");
        }
    }
}
