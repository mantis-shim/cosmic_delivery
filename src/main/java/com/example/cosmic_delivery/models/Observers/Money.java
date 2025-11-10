package com.example.cosmic_delivery.models.Observers;

import com.example.cosmic_delivery.models.Spaceship;
import javafx.scene.text.Text;

public class Money implements Observer {
    Text money;
    Spaceship spaceship;

    public Money(Text money, Spaceship spaceship) {
        this.spaceship = spaceship;
        this.money = money;
    }

    @Override
    public void update() {
        money.setText(String.valueOf(spaceship.getMoney()) + "$");
    }
}
