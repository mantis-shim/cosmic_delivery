package com.example.cosmic_delivery.models;

import com.example.cosmic_delivery.fxControllers.GameUI;
import lombok.Getter;
import lombok.Setter;

import java.rmi.UnexpectedException;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class Planet {
    protected String name;
    protected double refuelPrice;
    protected GameUI gameUI;
    protected List<Route> routes;

    public Planet(String name, double refuelPrice, GameUI gameUI) {
        this.name = name;
        this.refuelPrice = refuelPrice;
        this.gameUI = gameUI;
        this.routes = new ArrayList<>();
    }

    public List<Planet> getConnectedPlanets() {
        List<Planet> connected = new ArrayList<>();
        for (Route route : routes) {
            if (route.getPlanetA() == this) {
                connected.add(route.getPlanetB());
            } else if (route.getPlanetB() == this) {
                connected.add(route.getPlanetA());
            }
        }
        return connected;
    }

    public Route getRouteTo(Planet other) {
        for (Route route : routes) {
            if ((route.getPlanetA() == this && route.getPlanetB() == other) ||
                    (route.getPlanetB() == this && route.getPlanetA() == other)) {
                return route;
            }
        }
        return null;
    }

    public Route connectTo(Planet other, int fuelCost, int risk) {
        Route route = new Route(this, other, fuelCost, risk);
        routes.add(route);
        other.routes.add(route);
        return route;
    }


    public abstract void onArrival(Spaceship spaceship);

    @Override
    public String toString() {
        return name;
    }
}

