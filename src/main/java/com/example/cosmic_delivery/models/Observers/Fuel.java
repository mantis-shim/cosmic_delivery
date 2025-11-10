package com.example.cosmic_delivery.models.Observers;

import com.example.cosmic_delivery.models.Spaceship;
import javafx.scene.control.ProgressBar;
import javafx.scene.text.Text;

public class Fuel implements Observer {
    ProgressBar progressBar;
    Spaceship spaceship;
    Text fuelText;

    public Fuel(ProgressBar progressBar, Text fuelText, Spaceship spaceship) {
        this.progressBar = progressBar;
        this.spaceship = spaceship;
        this.fuelText = fuelText;
    }

    @Override
    public void update() {
        progressBar.setProgress((double) spaceship.getFuel() / spaceship.getFuelTank());
        fuelText.setText(spaceship.getFuel() + "l/" + spaceship.getFuelTank() + "l");
    }
}
