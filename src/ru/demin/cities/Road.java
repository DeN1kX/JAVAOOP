package ru.demin.cities;

public class Road {
    City destination;
    int cost;

    Road(City destination, int cost) {
        this.destination = destination;
        this.cost = cost;
    }
}
