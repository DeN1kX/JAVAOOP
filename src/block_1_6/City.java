package block_1_6;

import java.util.ArrayList;
import java.util.Arrays;

public class City {
    private final String name;
    private final ArrayList<Road> roads = new ArrayList<>();

    City(String name){
        this.name = name;
    }

    City(String name, Road...roads){
        this.name = name;
        for(Road road : roads){
            addRoads(road.getDestination(),road.getCost());
        }
    }

    public String getName() {
        return name;
    }

    public void addRoads(City destination, int cost){
        for(int i = 0; i < roads.size(); i++){
            Road road = roads.get(i);
            if(road.getDestination() == destination){
                roads.set(i,new Road(destination,cost));
                return;
            }
        }
        roads.add(new Road(destination,cost));
    }

    public void removeRoad(City destination){
        for(int i = 0; i < roads.size(); i++){
            if(roads.get(i).getDestination() == destination){
                roads.remove(i);
                return;
            }
        }
    }

    public ArrayList<Road> getRoads(){
        return new ArrayList<>(roads);
    }

    @Override
    public String toString() {
        return "City{" +
                "name='" + name + '\'' +
                ", roads=" + roads +
                '}';
    }
}
