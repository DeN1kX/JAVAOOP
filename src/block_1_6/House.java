package block_1_6;

public class House {
    private final int n;

    public House(int n) {
        if(n <= 0){
            throw new IllegalArgumentException("Кол во этажей должнобыть больше 0");
        }
        this.n = n;
    }

    public String toString() {
        if(n % 10 == 1 && n % 100 != 11){
            return("Дом с " + n + " этажом");
        }else{
            return("Дом с " + n + " этажами");
        }
    }

    public int getFloors() {
        return n;
    }
}
