package com.example.cosmic_delivery.models.SpaceEvents;

import com.example.cosmic_delivery.models.Spaceship;

import java.util.Random;

public class FuelLeakEvent implements SpaceEvent {
    @Override
    public SpaceEventResult apply(Spaceship spaceship) {
        Random random = new Random();
        int fuelLosses = random.nextInt(30);
        if (spaceship.getFuel() > fuelLosses) {
            spaceship.removeFuel(fuelLosses);
            return new SpaceEventResult("You fixed the leak! But lost " + fuelLosses + "l of fuel.",
                    false);
        } else {
            spaceship.setFuel(0);
            return new SpaceEventResult("You didn't fix the leak fast enough. You won't reach your destination. GAME OVER!",
                    true);
        }
    }
    @Override
    public String getName() {
        return "Fuel Leak";
    }
    @Override
    public String getDescription() {
        return "A rock hit your fuel tank and the fuel tank started leaking";
    }
}
