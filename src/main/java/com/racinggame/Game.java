
package com.racinggame;

public class Game {

    private Player player1;
    private Player player2;

    private Track track;
    private int totalLaps;

    private double raceTime;
    private boolean raceStarted;
    private boolean raceFinished;

    private Player winner;

    public Game(Vehicle v1, Vehicle v2, int totalLaps) {

        this.totalLaps = totalLaps;

        player1 = new Player("Player 1", v1, 420, 210);
        player2 = new Player("Player 2", v2, 420, 180);

        track = new Track();

        raceTime = 0;
        raceStarted = false;
        raceFinished = false;
    }

    public Player getPlayer1() { return player1; }

    public Player getPlayer2() { return player2; }

    public Track getTrack() { return track; }

    public double getRaceTime() { return raceTime; }

    public boolean isRaceStarted() { return raceStarted; }

    public boolean isRaceFinished() { return raceFinished; }

    public Player getWinner() { return winner; }

    public void startRace() { raceStarted = true; }

    public void update(double deltaTime) {

        if (!raceStarted || raceFinished) {
            return;
        }

        raceTime += deltaTime;

        player1.getVehicle().update(deltaTime);
        player2.getVehicle().update(deltaTime);

        checkWinner();
    }

    public void checkWinner() {

        if (player1.getLapCount() >= totalLaps) {
            winner = player1;
            raceFinished = true;
            player1.setFinished(true);
        } else if (player2.getLapCount() >= totalLaps) {
            winner = player2;
            raceFinished = true;
            player2.setFinished(true);
        }
    }

    public int getTotalLaps() { return totalLaps; }
}
