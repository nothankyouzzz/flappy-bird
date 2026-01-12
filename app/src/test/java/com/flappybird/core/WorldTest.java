package com.flappybird.core;

import org.junit.jupiter.api.Test;
import com.flappybird.core.World;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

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
        world.setHighScore(5);
        world.incrementScore();

        world.reset();

        assertEquals(0.0, world.getGroundOffsetX(), 1e-6);
        assertEquals(0.0, world.getBackgroundOffsetX(), 1e-6);
        assertEquals(GameConfig.BIRD_START_Y, world.getBird().getY(), 1e-6);
        assertEquals(0.0, world.getBird().getVelocityY(), 1e-6);
        assertEquals(0, world.getScore());
        assertEquals(5, world.getHighScore());
    }

    @Test
    void updatePipesRemovesOffscreenPairs() {
        World world = new World();
        world.addPipe(new PipePair(-71.0, 120.0, 160.0, 70.0));
        world.addPipe(new PipePair(100.0, 120.0, 160.0, 70.0));

        world.updatePipes(0.0);
        world.removeOffscreenPipes();

        assertEquals(1, world.getPipes().size());
        assertEquals(100.0, world.getPipes().get(0).getX(), 1e-6);
    }
}
