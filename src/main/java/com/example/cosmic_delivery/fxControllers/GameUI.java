package com.example.cosmic_delivery.fxControllers;

import com.example.cosmic_delivery.models.*;
import com.example.cosmic_delivery.models.Observers.Fuel;
import com.example.cosmic_delivery.models.Observers.Location;
import com.example.cosmic_delivery.models.Observers.Money;
import com.example.cosmic_delivery.models.SpaceEvents.SpaceEvent;
import com.example.cosmic_delivery.models.SpaceEvents.SpaceEventFactory;
import com.example.cosmic_delivery.models.SpaceEvents.SpaceEventResult;
import com.example.cosmic_delivery.models.Upgrades.Upgrade;
import com.example.cosmic_delivery.models.Upgrades.UpgradeFactory;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;

import java.awt.*;
import java.net.URL;
import java.util.*;
import java.util.List;

public class GameUI implements Initializable {
    @FXML
    public ProgressBar fuelBar;
    @FXML
    public Pane gamePane;
    @FXML
    public TextArea logger;

    @FXML
    public ImageView spaceshipImage;
    @FXML
    public ImageView earthImage;
    @FXML
    public ImageView marsImage;
    @FXML
    public ImageView neptuneImage;
    @FXML
    public ImageView venusImage;
    @FXML
    public ImageView jupiterImage;
    @FXML
    public ImageView uranusImage;

    @FXML
    public Line routeEarthMars;
    @FXML
    public Line routeEarthJupiter;
    @FXML
    public Line routeEarthUranus;
    @FXML
    public Line routeEarthVenus;
    @FXML
    public Line routeMarsNeptune;
    @FXML
    public Line routeMarsJupiter;
    @FXML
    public Line routeJupiterUranus;
    @FXML
    public Line routeJupiterNeptune;
    @FXML
    public Line routeJupiterVenus;
    @FXML
    public Line routeUranusVenus;
    @FXML
    public Line routeUranusNeptune;
    @FXML
    public Line routeUranusMars;


    @FXML
    public Text fuelText;

    @FXML
    public TableView<RouteDisplay> routeTable;
    @FXML
    public TableColumn<RouteDisplay, Integer> routeDangerCol;
    @FXML
    public TableColumn<RouteDisplay, Boolean> PlanetDangerCol;
    @FXML
    public TableColumn<RouteDisplay, Integer> fuelCol;
    @FXML
    public TableColumn<RouteDisplay, Double> fuelPriceCol;

    @FXML
    public TableView<Cargo> cargoTable;
    @FXML
    public TableColumn<Cargo, Boolean> onSpaceshipCol;
    @FXML
    public TableColumn<Cargo, Planet> toCol;
    @FXML
    public TableColumn<Cargo, Planet> fromCol;
    @FXML
    public TableColumn<Cargo, String> cargoNameCol;
    @FXML
    public TableColumn<Cargo, Integer> payCol;

    @FXML
    public Text refuelPriceText;
    @FXML
    public TextField refuelAmountField;
    @FXML
    public CheckBox weaponsCheck;
    @FXML
    public CheckBox unlimitedFuelCheck;
    @FXML
    public Text moneyText;
    @FXML
    public ComboBox destinationCombo;
    @FXML
    public Button goButton;
    @FXML
    public Button refuelButton;
    @FXML
    public Button upgradeButton;


    private UpgradeFactory upgradeFactory = new UpgradeFactory();
    private SpaceEventFactory eventFactory = new SpaceEventFactory();
    private Spaceship spaceship = new Spaceship(80, 120, 10000, null);
    private Map<Planet, ImageView> planetImages = new HashMap<Planet, ImageView>();
    private Map<Route, Line> routeLines = new HashMap<Route, Line>();
    private Map<Upgrade, CheckBox> upgradeChecks = new HashMap<Upgrade, CheckBox>();
    private ObservableList<Cargo> undeliveredCargos = FXCollections.observableArrayList();
   // private int spaceEventChance = 30;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        logger.setEditable(false);

        SafePlanet earth = new SafePlanet("Earth", 15, this);
        DangerousPlanet jupiter = new DangerousPlanet("Jupiter", 25, this);
        SafePlanet neptune = new SafePlanet("Neptune", 5, this);
        SafePlanet mars = new SafePlanet("Mars", 35, this);
        DangerousPlanet venus = new DangerousPlanet("Venus", 10, this);
        SafePlanet uranus = new SafePlanet("Uranus", 10, this);

        routeLines.put(earth.connectTo(mars, 60, 3), routeEarthMars);
        routeLines.put(earth.connectTo(venus, 50, 5), routeEarthVenus);
        routeLines.put(earth.connectTo(uranus, 60, 10), routeEarthUranus);
        routeLines.put(earth.connectTo(jupiter, 30, 10), routeEarthJupiter);
        routeLines.put(jupiter.connectTo(mars, 35, 1), routeMarsJupiter);
        routeLines.put(jupiter.connectTo(venus, 50, 7), routeJupiterVenus);
        routeLines.put(jupiter.connectTo(uranus, 35, 2), routeJupiterUranus);
        routeLines.put(jupiter.connectTo(neptune, 40, 4), routeJupiterNeptune);
        routeLines.put(venus.connectTo(uranus, 30, 10), routeUranusVenus);
        routeLines.put(mars.connectTo(neptune, 100, 1), routeMarsNeptune);
        routeLines.put(uranus.connectTo(neptune, 30, 3), routeUranusNeptune);
        routeLines.put(uranus.connectTo(mars, 90, 2), routeUranusMars);

        planetImages.put(earth, earthImage);
        planetImages.put(mars, marsImage);
        planetImages.put(venus, venusImage);
        planetImages.put(uranus, uranusImage);
        planetImages.put(neptune, neptuneImage);
        planetImages.put(jupiter, jupiterImage);

        upgradeChecks.put(upgradeFactory.getUpgrade("Weapons"), weaponsCheck);
        upgradeChecks.put(upgradeFactory.getUpgrade("Unlimited Fuel Tank"), unlimitedFuelCheck);

        unlimitedFuelCheck.setText("Unlimited Fuel Tank " + upgradeFactory.getUpgrade("Unlimited Fuel Tank").getPrice() + "$");
        weaponsCheck.setText("Weapons " + upgradeFactory.getUpgrade("Weapons").getPrice() + "$");

        spaceship.setLocation(earth);
        Object[][] cargoData = {
                {"Mail", earth, mars, 800},
                {"Books", uranus, neptune, 250},
                {"Unknown", mars, venus, 1500},
        };
        for (Object[] data : cargoData) {
            undeliveredCargos.add(new Cargo(
                    (String) data[0],
                    (Planet) data[1],
                    (Planet) data[2],
                    (Integer) data[3]
            ));
        }

        Money moneyObserver = new Money(moneyText, spaceship);
        Fuel fuelBarObserver = new Fuel(fuelBar, fuelText, spaceship);
        Location locationObserver = new Location(refuelPriceText, spaceship, routeLines);
        spaceship.addObserver(fuelBarObserver);
        spaceship.addObserver(moneyObserver);
        spaceship.addObserver(locationObserver);

        refuelPriceText.setText(spaceship.getLocation().getRefuelPrice() + "$/l");
        moneyText.setText(spaceship.getMoney() + "$");
        fuelBar.setProgress((double) spaceship.getFuel() / spaceship.getFuelTank());
        fuelText.setText(spaceship.getFuel() + "l/" + spaceship.getFuelTank() + "l");
        setComboBox();
        cargoNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        payCol.setCellValueFactory(new PropertyValueFactory<>("reward"));
        fromCol.setCellValueFactory(new PropertyValueFactory<>("source"));
        toCol.setCellValueFactory(new PropertyValueFactory<>("destination"));
        onSpaceshipCol.setCellValueFactory(cellData -> {
            Cargo cargo = (Cargo) cellData.getValue();
            return new SimpleBooleanProperty(spaceship.getCargos().contains(cargo));
        });
        onSpaceshipCol.setCellFactory(CheckBoxTableCell.forTableColumn(onSpaceshipCol));

        routeDangerCol.setCellValueFactory(new PropertyValueFactory<>("routeDanger"));
        fuelCol.setCellValueFactory(new PropertyValueFactory<>("fuelCost"));
        fuelPriceCol.setCellValueFactory(new PropertyValueFactory<>("fuelPrice"));
        PlanetDangerCol.setCellValueFactory(new PropertyValueFactory<>("planetDanger"));
        PlanetDangerCol.setCellFactory(CheckBoxTableCell.forTableColumn(PlanetDangerCol));

        destinationCombo.valueProperty().addListener((observable, oldValue, newValue) -> updateImageOpacity((Planet) newValue));
        destinationCombo.valueProperty().addListener((observable, oldValue, newValue) -> reloadTableData());
    }

    private void setComboBox() {
        destinationCombo.getItems().clear();
        destinationCombo.getItems().addAll(spaceship.getLocation().getConnectedPlanets());
    }

    public void reloadTableData() {
        routeTable.getItems().clear();
        cargoTable.getItems().clear();
        if (!destinationCombo.getSelectionModel().isEmpty()) {
            Planet selectedDestination = (Planet) destinationCombo.getSelectionModel().getSelectedItem();
            RouteDisplay route = new RouteDisplay(spaceship.getLocation(), selectedDestination);
            routeTable.getItems().add(route);
        }
        cargoTable.getItems().addAll(undeliveredCargos);
    }

    private void updateImageOpacity(Planet selected) {
        planetImages.values().forEach(imageView -> imageView.setOpacity(0.3));
        if (selected != null) {
            ImageView img = planetImages.get(selected);
            img.setOpacity(1);
        }
        planetImages.get(spaceship.getLocation()).setOpacity(1);
    }

    public void log(String message) {
        logger.appendText(message + "\n");
    }

    public void disableFXML() {
        destinationCombo.setDisable(true);
        refuelButton.setDisable(true);
        goButton.setDisable(true);
        upgradeButton.setDisable(true);
        unlimitedFuelCheck.setDisable(true);
        weaponsCheck.setDisable(true);
    }

    public void handleGameOver() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText("Mission failed");
        alert.setContentText("You didn't deliver the cargo!");
        alert.showAndWait();
        disableFXML();
    }

    public void handleGameWin() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Game Won");
        alert.setHeaderText("You Won!");
        alert.setContentText("You delivered all the cargo!");
        alert.showAndWait();
        disableFXML();
    }

    public void setSpaceshipCoordinates(Planet planet) {
        ImageView planetImage = planetImages.get(planet);
        double planetCenterX = planetImage.getLayoutX() + planetImage.getFitWidth() / 2;
        double planetCenterY = planetImage.getLayoutY() + planetImage.getFitHeight() / 2;
        spaceshipImage.setLayoutX(planetCenterX - spaceshipImage.getFitWidth() / 2);
        spaceshipImage.setLayoutY(planetCenterY - spaceshipImage.getFitHeight() / 2);
    }

    public void landOnPlanet(Planet planet) {
        log("Landed on: " + planet.getName());
        setSpaceshipCoordinates(planet);
        spaceship.setLocation(planet);
        updateImageOpacity(null);
        setComboBox();
        Iterator<Cargo> iterator = undeliveredCargos.iterator();
        while (iterator.hasNext()) {
            Cargo cargo = iterator.next();
            if (spaceship.getCargos().contains(cargo) && cargo.getDestination().equals(planet)) {
                log("Delivered " + cargo.getName() + " to " + planet.getName());
                log("Your reward: " + cargo.getReward());
                spaceship.addMoney(cargo.getReward());
                iterator.remove();
                reloadTableData();
                if (undeliveredCargos.isEmpty()) {
                    handleGameWin();
                }
            }
            if (cargo.getSource().equals(planet) && !spaceship.getCargos().contains(cargo)) {
                log("Picked up " + cargo.getName());
                spaceship.addCargo(cargo);
            }
        }
    }

    public void goToPlanet() {
        Planet destination = (Planet) destinationCombo.getSelectionModel().getSelectedItem();
        int fuelCost = spaceship.getLocation().getRouteTo(destination).getFuelCost();
        if (spaceship.getFuel() >= fuelCost) {
            log("Flying to " + destination.getName() + ". Lets hope for a safe flight!");
            spaceship.removeFuel(fuelCost);
            Random random = new Random();
            SpaceEvent spaceEvent = eventFactory.generateRandomSpaceEvent(10 * spaceship.getLocation().getRouteTo(destination).getRiskLevel());
            if (spaceEvent != null) {
                SpaceEventResult result = spaceEvent.apply(spaceship);
                log(result.getMessage());
                if (result.getGameOver()) {
                    handleGameOver();
                    return;
                }
            } else {
                log("This trip was safe!");
            }
            landOnPlanet(destination);
        } else {
            log("You dont have enough fuel to travel to: " + destination.getName() + " Choose a different route or refuel!");
        }
    }

    public void upgrade() {
        int price = 0;
        Map<Upgrade, CheckBox> upgrades = new HashMap<Upgrade, CheckBox>();
        for (Map.Entry<Upgrade, CheckBox> entry : upgradeChecks.entrySet()) {
            Upgrade upgradeKey = entry.getKey();
            CheckBox check = entry.getValue();
            if (check.isSelected() && !check.isDisabled()) {
                price += upgradeKey.getPrice();
                upgrades.put(upgradeKey, check);
            }
        }
        if (price == 0) {
            log("Please select an upgrade.");
            return;
        } else if (price > spaceship.getMoney()) {
            log("You dont have enough money to get selected upgrades");
            return;
        }
        for (Map.Entry<Upgrade, CheckBox> entry : upgrades.entrySet()) {
            Upgrade upgrade = entry.getKey();
            CheckBox checkBox = entry.getValue();
            if (spaceship.getMoney() >= upgrade.getPrice()) {
                spaceship.removeMoney(upgrade.getPrice());
                spaceship.addUpgrade(upgrade);
                upgrade.function(spaceship);
                log("Added Upgrade: " + upgrade.getName() + " To your spaceship");
                checkBox.setTextFill(Paint.valueOf("GREEN"));
                checkBox.setDisable(true);
            } else {
                log("You dont have enough money for " + upgrade.getName());
            }
        }
    }

    public void refuel() {
        try {
            int amount = Integer.parseInt(refuelAmountField.getText());
            if (spaceship.getMoney() < amount * spaceship.getLocation().getRefuelPrice()) {
                log("You dont have enough money!");
            } else if (spaceship.getFuel() + amount > spaceship.getFuelTank()) {
                log("You cant overfill your fuel!");
                return;
            } else {
                spaceship.removeMoney((int) (amount * spaceship.getLocation().getRefuelPrice()));
                spaceship.addFuel(amount);
                log("You filled " + amount + "l of fuel!");
            }
        } catch (Exception e) {
            log("Refuel amount must be a full number!");
        }
    }
}