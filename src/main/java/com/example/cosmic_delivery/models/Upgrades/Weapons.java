package com.example.cosmic_delivery.models.Upgrades;

import com.example.cosmic_delivery.models.Spaceship;

public class Weapons implements Upgrade{

    @Override
    public String getName() {
        return "Weapons";
    }

    @Override
    public Integer getPrice() {
        return 800;
    }

    @Override
    public void function(Spaceship spaceship) {
        spaceship.setCargoSurvivability(60);
    }
}
