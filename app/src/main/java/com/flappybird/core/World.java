package com.flappybird.core;

import java.util.ArrayList;
import java.util.List;

import com.flappybird.model.Bird;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

public class World {
    private final Bird bird;
    private final List<PipePair> pipes;
    private double groundOffsetX;
    private double backgroundOffsetX;
    private int score;
    private int highScore;

    public World() {
        this.bird = new Bird(
                GameConfig.BIRD_START_X,
                GameConfig.BIRD_START_Y,
                GameConfig.BIRD_WIDTH,
                GameConfig.BIRD_HEIGHT);
        this.pipes = new ArrayList<>();
        this.groundOffsetX = 0.0;
        this.backgroundOffsetX = 0.0;
        this.score = 0;
        this.highScore = 0;
    }

    public Bird getBird() {
        return bird;
    }

    public List<PipePair> getPipes() {
        return pipes;
    }

    public void addPipe(PipePair pipe) {
        if (pipe != null) {
            pipes.add(pipe);
        }
    }

    public void updatePipes(double dt) {
        for (PipePair pipe : pipes) {
            pipe.update(dt);
        }
    }

    public void removeOffscreenPipes() {
        pipes.removeIf(PipePair::isOffscreen);
    }

    public double getGroundOffsetX() {
        return groundOffsetX;
    }

    public double getBackgroundOffsetX() {
        return backgroundOffsetX;
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int highScore) {
        int sanitized = Math.max(highScore, 0);
        this.highScore = Math.max(sanitized, score);
    }

    public void incrementScore() {
        score++;
        if (score > highScore) {
            highScore = score;
        }
    }

    public void advanceScrolling(double dt) {
        groundOffsetX = wrapOffset(groundOffsetX + GameConfig.GROUND_SCROLL_SPEED * dt, GameConfig.GROUND_TILE_WIDTH);
        backgroundOffsetX = wrapOffset(backgroundOffsetX + GameConfig.BACKGROUND_SCROLL_SPEED * dt,
                GameConfig.BACKGROUND_TILE_WIDTH);
    }

    public void reset() {
        bird.reset();
        pipes.clear();
        groundOffsetX = 0.0;
        backgroundOffsetX = 0.0;
        score = 0;
    }

    private double wrapOffset(double value, double tileWidth) {
        if (tileWidth <= 0.0) {
            return 0.0;
        }
        double wrapped = value % tileWidth;
        return wrapped < 0 ? wrapped + tileWidth : wrapped;
    }
}
