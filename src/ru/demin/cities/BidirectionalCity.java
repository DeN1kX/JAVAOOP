package ru.demin.cities;

import java.util.ArrayList;

public class BidirectionalCity extends City {

    public BidirectionalCity(String name){
        super(name);
    }
    BidirectionalCity(String name, ArrayList<Road> roads){
        super(name,roads);
    }
    @Override
    public void addRoad(City destination, int cost) {
        super.addRoad(destination, cost);
        destination.addOneWayRoad(this,cost);
    }

    @Override
    public void removeRoad(City destination) {
        super.removeRoad(destination);
        destination.removeOneWayRoad(this);
    }
}
