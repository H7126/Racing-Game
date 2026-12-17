package com.racinggame;

import java.util.ArrayList;
import java.util.List;

public class Track {

    private List<Checkpoint> checkpoints;
    private List<TrackObject> objects;

    public Track() {
        checkpoints = new ArrayList<>();
        objects = new ArrayList<>();

        createCheckpoints();
        createObjects();
    }

    private void createCheckpoints() {

        // Top
        checkpoints.add(new Checkpoint(400, 50, 100, 110));

        // Right
        checkpoints.add(new Checkpoint(680, 200, 170, 100));

        // Bottom
        checkpoints.add(new Checkpoint(400, 440, 100, 110));

        // Left
        checkpoints.add(new Checkpoint(50, 200, 170, 100));
    }

    private void createObjects() {

        objects.add(new Obstacle(150, 145));
        objects.add(new Obstacle(750, 300));

        objects.add(new Boost(800, 145));
        objects.add(new Boost(150, 400));

        objects.add(new OilSpill(350, 490));
    }

    public List<Checkpoint> getCheckpoints() {
        return checkpoints;
    }

    public List<TrackObject> getObjects() {
        return objects;
    }
}