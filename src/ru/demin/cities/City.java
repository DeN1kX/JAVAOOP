package ru.demin.cities;

import java.util.ArrayList;

public class City {
    String name;
    private ArrayList<Road> roads = new ArrayList<>();

    public City(String name){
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof City)) return false;

        City other = (City) obj;

        if (roads.size() != other.roads.size()) {
            return false;
        }

        for (Road road : roads) {
            boolean found = false;

            for (Road otherRoad : other.roads) {
                if (road.destination == otherRoad.destination) {
                    found = true;
                    break;
                }
            }

            if (!found) return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        int result = 0;

        for (Road road : roads) {
            result += System.identityHashCode(road.destination);
        }

        return result;
    }
}