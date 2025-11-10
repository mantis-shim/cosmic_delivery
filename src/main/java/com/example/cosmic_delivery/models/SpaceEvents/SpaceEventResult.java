package com.example.cosmic_delivery.models.SpaceEvents;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SpaceEventResult {
    private String message;
    private Boolean gameOver;
    public SpaceEventResult(String message, Boolean gameOver) {
        this.message = message;
        this.gameOver = gameOver;
    }
}
