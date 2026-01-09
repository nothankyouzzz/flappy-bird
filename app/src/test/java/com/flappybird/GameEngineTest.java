package com.flappybird;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameEngineTest {
    @Test
    void updateConsumesJumpAndAppliesClampedDelta() {
        World world = new World();
        GameEngine engine = new GameEngine(world);
        engine.enqueueCommand(Command.JUMP);
        engine.update(1.0);
        double expectedVelocity = -GameConfig.JUMP_STRENGTH + GameConfig.GRAVITY * GameConfig.MAX_DT;
        assertEquals(expectedVelocity, world.getBird().getVelocityY(), 1e-6);
    }

    @Test
    void updateClampsBirdToGroundTop() {
        World world = new World();
        Bird bird = world.getBird();
        bird.setY(GameConfig.HEIGHT);
        bird.setVelocityY(120.0);

        GameEngine engine = new GameEngine(world);
        engine.update(0.0);

        double expectedMaxY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT - bird.getHeight();
        assertEquals(expectedMaxY, bird.getY(), 1e-6);
        assertEquals(0.0, bird.getVelocityY(), 1e-6);
    }
}
