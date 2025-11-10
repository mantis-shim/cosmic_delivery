package com.example.cosmic_delivery.models;

import com.example.cosmic_delivery.fxControllers.GameUI;

public class SafePlanet extends Planet {

    public SafePlanet(String name, double refuelPrice, GameUI gameUI) {
        super(name, refuelPrice, gameUI);
    }

    @Override
    public void onArrival(Spaceship spaceship) {
        gameUI.log("Arrived safe to planet " + name);
        gameUI.log("Fuel price is 1liter for " + refuelPrice);

    }
}
