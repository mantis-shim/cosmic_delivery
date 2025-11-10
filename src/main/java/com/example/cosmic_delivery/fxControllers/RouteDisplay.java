package com.example.cosmic_delivery.fxControllers;

import com.example.cosmic_delivery.models.DangerousPlanet;
import com.example.cosmic_delivery.models.Planet;
import javafx.beans.property.*;
import lombok.Getter;
import lombok.Setter;
public class RouteDisplay {
    public int getFuelCost() {
        return fuelCost.get();
    }

    public SimpleIntegerProperty fuelCostProperty() {
        return fuelCost;
    }

    public void setFuelCost(int fuelCost) {
        this.fuelCost.set(fuelCost);
    }

    public double getFuelPrice() {
        return fuelPrice.get();
    }

    public SimpleDoubleProperty fuelPriceProperty() {
        return fuelPrice;
    }

    public void setFuelPrice(double fuelPrice) {
        this.fuelPrice.set(fuelPrice);
    }

    public boolean isPlanetDanger() {
        return planetDanger.get();
    }

    public SimpleBooleanProperty planetDangerProperty() {
        return planetDanger;
    }

    public void setPlanetDanger(boolean planetDanger) {
        this.planetDanger.set(planetDanger);
    }

    public int getRouteDanger() {
        return routeDanger.get();
    }

    public SimpleIntegerProperty routeDangerProperty() {
        return routeDanger;
    }

    public void setRouteDanger(int routeDanger) {
        this.routeDanger.set(routeDanger);
    }

    private SimpleIntegerProperty fuelCost;
    private SimpleDoubleProperty fuelPrice;
    private SimpleBooleanProperty planetDanger;
    private SimpleIntegerProperty routeDanger;
    public RouteDisplay(Planet from, Planet to) {
        fuelCost = new SimpleIntegerProperty(from.getRouteTo(to).getFuelCost());
        fuelPrice = new SimpleDoubleProperty(to.getRefuelPrice());
        if (to instanceof DangerousPlanet) {
            planetDanger = new SimpleBooleanProperty(true);
        } else  {
            planetDanger = new SimpleBooleanProperty(false);
        }
        routeDanger = new SimpleIntegerProperty(from.getRouteTo(to).getRiskLevel());
    }
}
