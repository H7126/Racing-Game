package com.racinggame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class VehicleSelectionScreen {

    private Stage stage;

    private ComboBox<Vehicle> player1Combo;
    private ComboBox<Vehicle> player2Combo;

    private ComboBox<Integer> lapsCombo;

    private Label player1Stats;
    private Label player2Stats;

    public VehicleSelectionScreen(Stage stage) {
        this.stage = stage;
    }

    public void show() {

        Label title = new Label("RACING GAME");
        title.setFont(new Font(30));

        Label p1Label = new Label("PLAYER 1");
        Label p2Label = new Label("PLAYER 2");

        player1Combo = new ComboBox<>();
        player2Combo = new ComboBox<>();

        player1Combo.getItems().addAll( new SportsCar(), new Truck(), new Bike() );

        player2Combo.getItems().addAll( new SportsCar(), new Truck(), new Bike() );

        StringConverter<Vehicle> converter = new StringConverter<Vehicle>() {

            @Override
            public String toString(Vehicle vehicle) {
                return vehicle == null ? "" : vehicle.getName();
            }

            @Override
            public Vehicle fromString(String string) {
                return null;
            }
        };

        player1Combo.setConverter(converter);
        player2Combo.setConverter(converter);

        player1Combo.setValue(player1Combo.getItems().get(0));
        player2Combo.setValue(player2Combo.getItems().get(1));

        player1Stats = new Label();
        player2Stats = new Label();

        updateStats(player1Combo.getValue(), player1Stats);
        updateStats(player2Combo.getValue(), player2Stats);

        player1Combo.setOnAction(e -> updateStats(player1Combo.getValue(), player1Stats));

        player2Combo.setOnAction(e -> updateStats(player2Combo.getValue(), player2Stats));

        VBox player1Box = new VBox(15, p1Label, player1Combo, player1Stats );

        VBox player2Box = new VBox(15, p2Label, player2Combo, player2Stats );

        player1Box.setAlignment(Pos.CENTER);
        player2Box.setAlignment(Pos.CENTER);

        HBox playersBox = new HBox(80, player1Box, player2Box );

        playersBox.setAlignment(Pos.CENTER);

        Label lapsLabel = new Label("Number of Laps");

        lapsCombo = new ComboBox<>();
        lapsCombo.getItems().addAll(1, 3, 5);
        lapsCombo.setValue(3);

        Button startButton = new Button("START RACE");

        startButton.setOnAction(e -> startRace());

        VBox center = new VBox(25, playersBox, lapsLabel, lapsCombo, startButton );

        center.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();

        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);
        BorderPane.setMargin(title, new Insets(30));

        root.setCenter(center);

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 1000, 650);

        stage.setTitle("Racing Game");
        stage.setScene(scene);
        stage.show();
    }

    private void updateStats(Vehicle vehicle, Label label) {
        label.setText( "Max Speed: " + vehicle.getMaxSpeed() + "\nAcceleration: " + vehicle.getAcceleration() + "\nHandling: " + vehicle.getHandling() );
    }

    private void startRace() {

        Vehicle v1 = player1Combo.getValue();
        Vehicle v2 = player2Combo.getValue();

        int laps = lapsCombo.getValue();

        RaceScreen race = new RaceScreen(
                stage, v1, v2, laps
        );

        race.show();
    }
}