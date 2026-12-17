package com.racinggame;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class WinnerScreen {

    private Stage stage;
    private Game game;

    public WinnerScreen(Stage stage, Game game) {
        this.stage = stage;
        this.game = game;
    }

    public void show() {

        Label title = new Label("RACE FINISHED!");

        title.setFont(new Font(35));

        Player winner = game.getWinner();

        Label winnerLabel = new Label( "Winner: " + winner.getName() );

        winnerLabel.setFont(new Font(25));

        Label timeLabel = new Label( "Total Time: " + String.format("%.2f", game.getRaceTime()) + " Seconds" );

        Button restartButton = new Button("RESTART");

        Button menuButton = new Button("BACK TO MENU");

        restartButton.setOnAction(e -> {

            RaceScreen race = new RaceScreen( stage, game.getPlayer1().getVehicle(), game.getPlayer2().getVehicle(), game.getTotalLaps() );
            race.show();
        });

        menuButton.setOnAction(e -> {

            VehicleSelectionScreen menu =
                    new VehicleSelectionScreen(stage);

            menu.show();
        });

        VBox root = new VBox( 25, title, winnerLabel, timeLabel, restartButton, menuButton );

        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 1000, 650);

        stage.setScene(scene);
        stage.setTitle("Winner");
        stage.show();
    }
}