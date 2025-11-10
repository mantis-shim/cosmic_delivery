package com.example.cosmic_delivery.models.SpaceEvents;

import com.example.cosmic_delivery.models.Spaceship;

import java.util.Random;

public class PirateAttackEvent implements SpaceEvent {
    @Override
    public SpaceEventResult apply(Spaceship spaceship) {
        Random random = new Random();
        int chance = random.nextInt(100);
        if (spaceship.getCargos().isEmpty() && (spaceship.getMoney() > 100)) {
            spaceship.removeMoney(100);
            return new SpaceEventResult(
                    "Pirates couldn't find any cargo onboard, but found 100$ which they took and let you go.",
                    false);
        } else if (spaceship.getCargos().isEmpty() && (spaceship.getMoney() < 100)) {
            if (chance < spaceship.getCargoSurvivability()) {
                return new SpaceEventResult(
                        "Pirates decided to kill you. GAME OVER",
                        true
                );
            } else {
                return new SpaceEventResult("Pirates couldn't find any cargo and money on board.",
                        false
                );
            }
        } else if (!spaceship.getCargos().isEmpty()) {
            if (chance < 10) {
                return new SpaceEventResult("Pirates couldn't find any cargo onboard. Nice hiding! You are free to go",
                        false);
            } else {
                chance = random.nextInt(100);
                if (chance < spaceship.getCargoSurvivability()) {
                    return new SpaceEventResult("You managed to fight off pirates. RUN!",
                            false);
                } else {
                    return new SpaceEventResult("PIRATES TOOK YOUR CARGO! GAME OVER",
                            true);
                }
            }
        }
        return new SpaceEventResult("UNKNOWN OUTCOME!", false);
    }

    @Override
    public String getName() {
        return "Pirate Attack";
    }

    @Override
    public String getDescription() {
        return "Space pirates ambush and they are trying to steal your cargo!";
    }
}
