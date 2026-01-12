package com.flappybird.core;

import com.flappybird.model.Bird;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

public class CollisionSystem {
    public boolean checkCollision(World world) {
        Bird bird = world.getBird();
        double birdLeft = bird.getX();
        double birdRight = bird.getX() + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();

        if (birdTop <= 0.0) {
            return true;
        }

        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        if (birdBottom >= groundY) {
            return true;
        }

        for (PipePair pipe : world.getPipes()) {
            double pipeLeft = pipe.getX();
            double pipeRight = pipe.getX() + pipe.getWidth();
            if (birdRight <= pipeLeft || birdLeft >= pipeRight) {
                continue;
            }
            double gapTop = pipe.getGapTop();
            double gapBottom = gapTop + pipe.getGapHeight();
            if (birdTop < gapTop || birdBottom > gapBottom) {
                return true;
            }
        }

        return false;
    }
}
