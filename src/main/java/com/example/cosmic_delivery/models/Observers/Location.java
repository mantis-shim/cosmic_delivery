package com.example.cosmic_delivery.models.Observers;

import com.example.cosmic_delivery.models.Planet;
import com.example.cosmic_delivery.models.Route;
import com.example.cosmic_delivery.models.Spaceship;
import javafx.scene.text.Text;

import javafx.scene.shape.Line;

import java.util.List;
import java.util.Map;

public class Location implements Observer {
    private Text refuelPrice;
    private Spaceship spaceship;
    private Map<Route, Line> routeLines;

    public Location(Text refuelPrice, Spaceship spaceship, Map<Route, Line> routeLines) {
        this.refuelPrice = refuelPrice;
        this.spaceship = spaceship;
        this.routeLines = routeLines;
    }


    @Override
    public void update() {
        Planet current = spaceship.getLocation();
        refuelPrice.setText(String.valueOf(current.getRefuelPrice()) + "$/l");

        List<Route> routes = current.getRoutes();
        routeLines.values().forEach(line -> line.setVisible(false));
        for (Route route : routes) {
            javafx.scene.shape.Line line = routeLines.get(route);
            if (line != null) {
                line.setVisible(true);
            }
        }
    }
}
