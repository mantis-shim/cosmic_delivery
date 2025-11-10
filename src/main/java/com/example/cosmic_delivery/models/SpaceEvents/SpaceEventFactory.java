package com.example.cosmic_delivery.models.SpaceEvents;

import java.util.List;
import java.util.Random;

public class SpaceEventFactory {
    private Random random = new Random();
    public SpaceEvent generateRandomSpaceEvent(int chanceOfEvent) {
        List<SpaceEvent> events = List.of(
                new PirateAttackEvent(),
                new FuelLeakEvent()
        );
        int chance =  random.nextInt(100);
        if (chance < chanceOfEvent) {
            return events.get(random.nextInt(events.size()));
        }
        return null;
    }
}
