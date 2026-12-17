package com.racinggame;

import java.util.HashSet;
import java.util.Set;

import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;


public class RaceScreen {

    private Stage stage;
    private Game game;
    private Pane trackPane;

    private ImageView car1;
    private ImageView car2;

    private Label player1HUD;
    private Label player2HUD;
    private Label timerLabel;
    private Label countdownLabel;

    private Set<KeyCode> keys = new HashSet<>();
    private Set<TrackObject> player1Hit = new HashSet<>();
    private Set<TrackObject> player2Hit = new HashSet<>();

    private AnimationTimer timer;
    private long lastTime = 0;

    private double countdown = 3;
    private boolean countdownFinished = false;

    private final double FINISH_X = 450;

    private double player1Heading = 0;
    private double player2Heading = 0;

    private double player1SlipHeading = 0;
    private double player2SlipHeading = 0;

  private final double TURN_FACTOR = 0.12;

    public RaceScreen(Stage stage, Vehicle v1, Vehicle v2, int laps) {
        this.stage = stage;
        game = new Game(v1, v2, laps);
    }

    public void show() {
        trackPane = new Pane();
        trackPane.setPrefSize(900, 600);

        drawTrack();
        drawObjects();

        game.getPlayer1().setPosition(420, 90);
        game.getPlayer2().setPosition(420, 120);

       Vehicle v1 = game.getPlayer1().getVehicle();
       Vehicle v2 = game.getPlayer2().getVehicle();
       
       car1 = createcar(getVehicleImage(v1), 34, 58);
       car2 = createcar(getVehicleImage(v2), 42, 65);

        updateCarPositions();
        trackPane.getChildren().addAll(car1, car2);

        player1HUD = new Label();
        player2HUD = new Label();
        timerLabel = new Label("Time: 0.0");

        VBox hud = new VBox(10, player1HUD, player2HUD, timerLabel);
        hud.setAlignment(Pos.CENTER);
        hud.setStyle("-fx-background-color: lightgray; -fx-padding: 12;");

        countdownLabel = new Label("3");
        countdownLabel.setFont(new Font(55));
        countdownLabel.setTextFill(Color.WHITE);

        StackPane center = new StackPane(trackPane, countdownLabel);
        BorderPane root = new BorderPane();
        root.setTop(hud);
        root.setCenter(center);

        Scene scene = new Scene(root, 1000, 700);
        scene.setOnKeyPressed(e -> keys.add(e.getCode()));
        scene.setOnKeyReleased(e -> keys.remove(e.getCode()));

        stage.setScene(scene);
        stage.setTitle("Racing Game");
        stage.show();

        scene.getRoot().requestFocus();
        startGameLoop();
    }

    private void drawTrack() {
        Rectangle grass = new Rectangle(0, 0, 900, 600);
        grass.setFill(Color.DARKGREEN);

        Rectangle road = new Rectangle(50, 50, 800, 500);
        road.setArcWidth(100);
        road.setArcHeight(100);
        road.setFill(Color.GRAY);

        Rectangle innerGrass = new Rectangle(220, 160, 460, 280);
        innerGrass.setFill(Color.DARKGREEN);

        Rectangle finishLine = new Rectangle(FINISH_X, 50, 8, 110);
        finishLine.setFill(Color.WHITE);

        trackPane.getChildren().addAll(grass, road, innerGrass, finishLine);
    }

    private void drawObjects() {
        for (TrackObject object : game.getTrack().getObjects()) {
            Circle shape = new Circle(object.getX(), object.getY(), 12);

            if (object instanceof Obstacle) {
                shape.setFill(Color.ORANGE);
            } else if (object instanceof Boost) {
                shape.setFill(Color.CYAN);
            } else if (object instanceof OilSpill) {
                shape.setFill(Color.BLACK);
            }

            trackPane.getChildren().add(shape);
        }
    }

    private ImageView createcar(String imageName, double width, double height) {

        var stream = getClass().getResourceAsStream("/images/" + imageName);

        if (stream == null) {
            throw new IllegalArgumentException("Image not found: " + imageName);
        }

        Image image = new Image(stream);

        ImageView car = new ImageView(image);

        car.setFitWidth(width);
        car.setFitHeight(height);
        car.setPreserveRatio(true);
        car.setSmooth(true);

        return car;
    }
   
    private String getVehicleImage(Vehicle vehicle) {

        if (vehicle instanceof Bike) { return "bike.png"; }

        if (vehicle instanceof Truck) { return "truck.png"; }

        if (vehicle instanceof SportsCar) { return "sports_car.png"; }

        return "sports_car.png";
    }
    
    private void updateCarPositions() {

        car1.setX( game.getPlayer1().getX() - car1.getFitWidth() / 2 );

        car1.setY( game.getPlayer1().getY() - car1.getFitHeight() / 2 );

        car1.setRotate(Math.toDegrees(player1Heading) + 90);

        car2.setX( game.getPlayer2().getX() - car2.getFitWidth() / 2 );

        car2.setY( game.getPlayer2().getY() - car2.getFitHeight() / 2 );

        car2.setRotate(Math.toDegrees(player2Heading) + 90);
    }  

    private void startGameLoop() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }

                double dt = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                dt = Math.min(dt, 0.05);

                if (!countdownFinished) {
                    updateCountdown(dt);
                    return;
                }

                updateGame(dt);
            }
        };
        timer.start();
    }

    private void updateCountdown(double dt) {
        countdown -= dt;

        if (countdown > 0) {
            countdownLabel.setText(String.valueOf((int) Math.ceil(countdown)));
        } else if (countdown > -0.8) {
            countdownLabel.setText("GO!");
        } else {
            countdownLabel.setVisible(false);
            countdownFinished = true;
            game.startRace();
        }
    }

    private void updateGame(double dt) {
        movePlayer1(dt);
        movePlayer2(dt);

        checkTrackObjects(game.getPlayer1(), player1Hit);
        checkTrackObjects(game.getPlayer2(), player2Hit);

        checkCheckpoints(game.getPlayer1());
        checkCheckpoints(game.getPlayer2());

        game.update(dt);

        updateCarPositions();
        updateHUD();

        if (game.isRaceFinished()) {
            timer.stop();
            new WinnerScreen(stage, game).show();
        }
    }

    private void movePlayer1(double dt) {
        Player player = game.getPlayer1();
        Vehicle vehicle = player.getVehicle();

        boolean accelerating = keys.contains(KeyCode.W);
        boolean braking = keys.contains(KeyCode.S);
        boolean left = keys.contains(KeyCode.A);
        boolean right = keys.contains(KeyCode.D);

        player1Heading = moveVehicle( player, vehicle, player1Heading, accelerating, braking, left, right, dt, true );
    }

    private void movePlayer2(double dt) {
        Player player = game.getPlayer2();
        Vehicle vehicle = player.getVehicle();

        boolean accelerating = keys.contains(KeyCode.UP);
        boolean braking = keys.contains(KeyCode.DOWN);
        boolean left = keys.contains(KeyCode.LEFT);
        boolean right = keys.contains(KeyCode.RIGHT);

        player2Heading = moveVehicle( player, vehicle, player2Heading, accelerating, braking, left, right, dt, false );
    }

    private double moveVehicle(Player player, Vehicle vehicle, double heading, boolean accelerating, boolean braking, boolean left, boolean right, double dt, boolean firstPlayer ) {

        if (accelerating) {
            vehicle.accelerate(dt);
        } else if (braking) {
            vehicle.brake(dt);
        } else {
            vehicle.slowDown(12 * dt);
        }

        boolean slipping = vehicle.isSlipping();

        if (!slipping && vehicle.getSpeed() != 0) {
            double turnDirection = 0;
            if (left) turnDirection -= 1;
            if (right) turnDirection += 1;

            double turnRate = vehicle.getHandling() * TURN_FACTOR;
            double speedRatio = Math.min(1.0, Math.abs(vehicle.getSpeed()) / Math.max(1.0, vehicle.getMaxSpeed() * 0.35));
            heading += turnDirection * turnRate * speedRatio * dt;

            if (firstPlayer) {
                player1SlipHeading = heading;
            } else {
                player2SlipHeading = heading;
            }
        }

        double movementHeading = heading;

        if (slipping) {
            movementHeading = firstPlayer ? player1SlipHeading : player2SlipHeading;
        }

        double distance = vehicle.getSpeed() * dt;
        double oldX = player.getX();
        double oldY = player.getY();

        double newX = oldX + Math.cos(movementHeading) * distance;
        double newY = oldY + Math.sin(movementHeading) * distance;

        if (isOnRoad(newX, newY)) {
            player.setPosition(newX, newY);
        } else {
            vehicle.slowDown(35 * dt);
        }

        return heading;
    }

    private boolean isOnRoad(double x, double y) {
        boolean insideOuter = x >= 50 && x <= 850 && y >= 50 && y <= 550;

        boolean insideInner = x >= 220 && x <= 680 && y >= 160 && y <= 440;

        return insideOuter && !insideInner;
    }

    private void checkTrackObjects(Player player, Set<TrackObject> hitObjects) {
        for (TrackObject object : game.getTrack().getObjects()) {
            double distance = Math.hypot( player.getX() - object.getX(), player.getY() - object.getY() );

            if (distance < 25 && !hitObjects.contains(object)) {
                object.applyEffect(player.getVehicle());
                hitObjects.add(object);

                if (object instanceof OilSpill) {
                    if (player == game.getPlayer1()) {
                        player1SlipHeading = player1Heading;
                    } else {
                        player2SlipHeading = player2Heading;
                    }
                }
            }
        }
    }

    private void checkCheckpoints(Player player) {
        int index = player.getCurrentCheckpoint();
        int totalCheckpoints = game.getTrack().getCheckpoints().size();

        if (index < totalCheckpoints) {
            Checkpoint checkpoint = game.getTrack().getCheckpoints().get(index);

            if (checkpoint.contains(player.getX(), player.getY())) {
                player.passCheckpoint();
            }
        }

        if (player.getCurrentCheckpoint() == totalCheckpoints) {
            if (player.getX() >= FINISH_X && player.getX() <= FINISH_X + 15 && player.getY() >= 50 && player.getY() <= 160) {
                player.completeLap(totalCheckpoints);
            }
        }
    }

    private void updateHUD() {
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        player1HUD.setText(
                "PLAYER 1 | " + p1.getVehicle().getName() + " | Lap: " + p1.getLapCount() + "/" + game.getTotalLaps() + " | Speed: " + (int) p1.getVehicle().getSpeed() + (p1.getVehicle().isSlipping() ? " | SLIPPING!" : "") 
                );

        player2HUD.setText(
                "PLAYER 2 | " + p2.getVehicle().getName() + " | Lap: " + p2.getLapCount() + "/" + game.getTotalLaps() + " | Speed: " + (int) p2.getVehicle().getSpeed()+ (p2.getVehicle().isSlipping() ? " | SLIPPING!" : "") 
                );

        timerLabel.setText("Time: " + String.format("%.1f", game.getRaceTime()));
    }
}