package block_1_6;


public class Road {
    private final City destination;
    private final int cost;

    Road(City destination, int cost){
        this.destination = destination;
        this.cost = cost;
    }
    public City getDestination(){
        return destination;
    }

    public int getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return destination.getName() + ":" + cost;
    }
}
