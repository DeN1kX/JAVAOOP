package ru.demin.cities;

import java.util.ArrayList;

public class City {
    String name;
    private ArrayList<Road> roads = new ArrayList<>();

    City(String name){
        this.name = name;
    }

    City(String name, ArrayList<Road> roads){
        this.name = name;
        for(Road r : roads){
            addRoad(r.destination, r.cost);
        }
    }

    public String toString() {
        String result = "";
        for (Road road : roads) {
            result += name + "-" + road.destination.name + "=" + road.cost + "  ";
        }
        return result;
    }

    public ArrayList<Road> getRoads() {
        return roads;
    }

    public void addOneWayRoad(City destination, int cost){
        for(Road road : roads){
            if(road.destination == destination){
                road.cost = cost;
                return;
            }
        }
        roads.add(new Road(destination, cost));
    }

    public void addRoad(City destination, int cost){
        addOneWayRoad(destination, cost);
    }

    public void removeOneWayRoad(City destination){
        for(int i = 0; i < roads.size(); i++ ){
            if(roads.get(i).destination == destination){
                roads.remove(i);
                return;
            }
        }
    }

    public void removeRoad(City destination){
        removeOneWayRoad(destination);
    }
}