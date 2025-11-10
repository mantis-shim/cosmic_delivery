package com.example.cosmic_delivery.models.Upgrades;

import javafx.scene.control.Alert;

public class UpgradeFactory {
    public Upgrade getUpgrade(String upgrade) {
        return switch (upgrade) {
            case ("Unlimited Fuel Tank") -> new UnlimitedFuelTank();
            case ("Weapons") -> new Weapons();
            default -> null;
        };
    }
}
