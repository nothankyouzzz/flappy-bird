package com.flappybird.render;

class ParallaxTracker {
    private final double tileWidth;
    private Double lastOffset;
    private double phase;

    ParallaxTracker(double tileWidth) {
        this.tileWidth = tileWidth;
    }

    double update(double offset) {
        if (lastOffset == null) {
            lastOffset = offset;
            phase = offset;
            return phase;
        }
        double delta = offset - lastOffset;
        double halfTile = tileWidth * 0.5;
        if (delta < -halfTile) {
            delta += tileWidth;
        } else if (delta > halfTile) {
            delta -= tileWidth;
        }
        phase += delta;
        lastOffset = offset;
        return phase;
    }

    static double wrap(double value, double period) {
        if (period <= 0.0) {
            return 0.0;
        }
        double wrapped = value % period;
        return wrapped < 0.0 ? wrapped + period : wrapped;
    }
}
