package com.flappybird.core;

import com.flappybird.model.Bird;
import com.flappybird.model.PipePair;

public class ScoreSystem {
    public void update(World world) {
        Bird bird = world.getBird();
        double birdCenterX = bird.getX() + bird.getWidth() / 2.0;
        for (PipePair pipe : world.getPipes()) {
            if (pipe.isScored()) {
                continue;
            }
            double pipeCenterX = pipe.getX() + pipe.getWidth() / 2.0;
            if (birdCenterX > pipeCenterX) {
                pipe.markScored();
                world.incrementScore();
            }
        }
    }
}
