package com.flappybird;

public class World {
    private final Bird bird;

    public World() {
        this.bird = new Bird(
            GameConfig.BIRD_START_X,
            GameConfig.BIRD_START_Y,
            GameConfig.BIRD_WIDTH,
            GameConfig.BIRD_HEIGHT
        );
    }

    public Bird getBird() {
        return bird;
    }

    public void reset() {
        bird.reset();
    }
}
