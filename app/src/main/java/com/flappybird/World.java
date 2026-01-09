package com.flappybird;

public class World {
    private final Bird bird;
    private double groundOffsetX;
    private double backgroundOffsetX;

    public World() {
        this.bird = new Bird(
            GameConfig.BIRD_START_X,
            GameConfig.BIRD_START_Y,
            GameConfig.BIRD_WIDTH,
            GameConfig.BIRD_HEIGHT
        );
        this.groundOffsetX = 0.0;
        this.backgroundOffsetX = 0.0;
    }

    public Bird getBird() {
        return bird;
    }

    public double getGroundOffsetX() {
        return groundOffsetX;
    }

    public double getBackgroundOffsetX() {
        return backgroundOffsetX;
    }

    public void advanceScrolling(double dt) {
        groundOffsetX = wrapOffset(groundOffsetX + GameConfig.GROUND_SCROLL_SPEED * dt, GameConfig.GROUND_TILE_WIDTH);
        backgroundOffsetX = wrapOffset(backgroundOffsetX + GameConfig.BACKGROUND_SCROLL_SPEED * dt, GameConfig.BACKGROUND_TILE_WIDTH);
    }

    public void reset() {
        bird.reset();
        groundOffsetX = 0.0;
        backgroundOffsetX = 0.0;
    }

    private double wrapOffset(double value, double tileWidth) {
        if (tileWidth <= 0.0) {
            return 0.0;
        }
        double wrapped = value % tileWidth;
        return wrapped < 0 ? wrapped + tileWidth : wrapped;
    }
}
