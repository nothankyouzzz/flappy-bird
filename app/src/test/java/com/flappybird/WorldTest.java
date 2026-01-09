package com.flappybird;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WorldTest {
    @Test
    void advanceScrollingWrapsOffsets() {
        World world = new World();
        double dt = 10.0;
        world.advanceScrolling(dt);

        double expectedGround = (GameConfig.GROUND_SCROLL_SPEED * dt) % GameConfig.GROUND_TILE_WIDTH;
        double expectedBackground = (GameConfig.BACKGROUND_SCROLL_SPEED * dt) % GameConfig.BACKGROUND_TILE_WIDTH;

        assertEquals(expectedGround, world.getGroundOffsetX(), 1e-6);
        assertEquals(expectedBackground, world.getBackgroundOffsetX(), 1e-6);
    }

    @Test
    void resetClearsScrollAndBirdPosition() {
        World world = new World();
        world.advanceScrolling(1.0);
        world.getBird().jump();
        world.getBird().update(0.1);

        world.reset();

        assertEquals(0.0, world.getGroundOffsetX(), 1e-6);
        assertEquals(0.0, world.getBackgroundOffsetX(), 1e-6);
        assertEquals(GameConfig.BIRD_START_Y, world.getBird().getY(), 1e-6);
        assertEquals(0.0, world.getBird().getVelocityY(), 1e-6);
    }
}
