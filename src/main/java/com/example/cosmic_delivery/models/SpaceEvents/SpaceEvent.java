package com.example.cosmic_delivery.models.SpaceEvents;

import com.example.cosmic_delivery.models.Spaceship;

public interface SpaceEvent {
    SpaceEventResult apply(Spaceship spaceship);

    String getName();
    String getDescription();
}
