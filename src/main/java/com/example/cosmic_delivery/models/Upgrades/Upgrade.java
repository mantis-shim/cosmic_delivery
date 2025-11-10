package com.example.cosmic_delivery.models.Upgrades;

import com.example.cosmic_delivery.models.Spaceship;

public interface Upgrade {
    String getName();
    Integer getPrice();
    void function(Spaceship spaceship);
}
