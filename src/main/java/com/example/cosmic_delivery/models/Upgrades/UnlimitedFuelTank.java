package com.example.cosmic_delivery.models.Upgrades;

import com.example.cosmic_delivery.models.Spaceship;

public class UnlimitedFuelTank implements Upgrade {
    @Override
    public String getName() {
        return "Unlimited Fuel Tank";
    }
    @Override
    public void function(Spaceship spaceship) {
        spaceship.setFuelTank(999999);
    }
    @Override
    public Integer getPrice() {
        return 3000;
    }
}
