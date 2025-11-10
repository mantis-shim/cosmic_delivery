package com.example.cosmic_delivery.models;

import com.example.cosmic_delivery.fxControllers.GameUI;

public class DangerousPlanet extends Planet {
    public DangerousPlanet(String name, double refuelPrice, GameUI gameUI) {
        super(name, refuelPrice, gameUI);
    }

    @Override
    public void onArrival(Spaceship spaceship) {
        gameUI.log("Arrived to dangerous planet " + name);
        gameUI.log("Fuel price is 1liter for " + refuelPrice);
        gameUI.log("Chance of losing cargo on departure is increased.");

    }
}
