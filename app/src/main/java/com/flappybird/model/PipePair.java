package com.flappybird.model;

import com.flappybird.model.GameConfig;

public class PipePair {
    private double x;
    private final double gapTop;
    private final double gapHeight;
    private final double width;
    private boolean scored;

    public PipePair(double x, double gapTop, double gapHeight, double width) {
        this.x = x;
        this.gapTop = gapTop;
        this.gapHeight = gapHeight;
        this.width = width;
        this.scored = false;
    }

    public void update(double dt) {
        x -= GameConfig.PIPE_SPEED * dt;
    }

    public boolean isOffscreen() {
        return x + width < 0.0;
    }

    public double getX() {
        return x;
    }

    public double getGapTop() {
        return gapTop;
    }

    public double getGapHeight() {
        return gapHeight;
    }

    public double getWidth() {
        return width;
    }

    public boolean isScored() {
        return scored;
    }

    public void markScored() {
        scored = true;
    }
}
