package com.example.cosmic_delivery.models;

import com.example.cosmic_delivery.models.Observers.Observer;
import com.example.cosmic_delivery.models.Upgrades.Upgrade;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Spaceship {
    private int fuel = 0, fuelTank = 0;
    private int money = 0;
    private List<Cargo> cargos;
    private Planet location;
    private int cargoSurvivability; // Chance of saving cargo during an event
    private List<Upgrade> upgrades;

    private List<Observer> observers;

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    public Spaceship(int fuel, int fuelTank, int money, Planet location) {
        this.fuel = fuel;
        this.fuelTank = fuelTank;
        this.money = money;
        this.cargos = new ArrayList<>();
        this.location = location;
        this.observers = new ArrayList<>();
        this.cargoSurvivability = 10;
        this.upgrades = new ArrayList<>();
    }

    public Spaceship() {
        this.observers = new ArrayList<>();
        this.money = 0;
        this.fuel = 0;
        this.fuelTank = 0;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    public void addFuel(int fuel) {
        this.fuel += fuel;
        notifyObservers();
    }
    public void removeFuel(int fuel) {
        this.fuel -= fuel;
        notifyObservers();
    }
    public void addMoney(int money) {
        this.money += money;
        notifyObservers();
    }
    public void removeMoney(int money) {
        this.money -= money;
        notifyObservers();
    }
    public void addFuelTank(int fuelTank) {
        this.fuelTank += fuelTank;
        notifyObservers();
    }
    public void addCargo(Cargo cargo) {
        this.cargos.add(cargo);
    }
    public void removeCargo(Cargo cargo) {
        this.cargos.remove(cargo);
    }
    public boolean hasCargo(Cargo cargo) {
        return this.cargos.contains(cargo);
    }
    public void setFuel(int fuel) {
        this.fuel = fuel;
        notifyObservers();
    }
    public void setFuelTank(int fuelTank) {
        this.fuelTank = fuelTank;
        notifyObservers();
    }
    public void setLocation(Planet location) {
        this.location = location;
        notifyObservers();
    }
    public void addUpgrade(Upgrade upgrade) {
        this.upgrades.add(upgrade);
    }
}
