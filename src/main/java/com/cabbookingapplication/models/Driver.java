package com.cabbookingapplication.models;

import lombok.Getter;

@Getter
public class Driver {
    private final String name;
    private final String gender;
    private final int age;
    private final Vehicle vehicle;
    private Location currentLocation;
    private volatile boolean available = true;

    public Driver(String name, String gender, int age,
                  Vehicle vehicle, Location location) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.vehicle = vehicle;
        this.currentLocation = location;
    }

    public void markUnavailable() {
        this.available = false;
    }
}
