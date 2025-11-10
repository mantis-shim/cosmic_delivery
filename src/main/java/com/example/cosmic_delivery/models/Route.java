package com.example.cosmic_delivery.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Route {
    private Planet planetA, planetB;
    private int fuelCost;
    private int riskLevel;
    public Route(Planet planetA, Planet planetB, int fuelCost, int riskLevel) {
        this.planetA = planetA;
        this.planetB = planetB;
        this.fuelCost = fuelCost;
        this.riskLevel = riskLevel;
    }

    @Override
    public String toString() {

        return planetA.getName() +" "+ planetB.getName();
    }
}
