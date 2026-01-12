package com.flappybird.core;

import org.junit.jupiter.api.Test;
import com.flappybird.core.CollisionSystem;
import com.flappybird.core.World;
import com.flappybird.model.Bird;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollisionSystemTest {
    @Test
    void detectsCollisionWithPipe() {
        World world = new World();
        Bird bird = world.getBird();
        bird.setY(100.0);
        world.addPipe(new PipePair(bird.getX(), 220.0, 160.0, 70.0));

        CollisionSystem collisionSystem = new CollisionSystem();

        assertTrue(collisionSystem.checkCollision(world));
    }

    @Test
    void ignoresPipeWhenBirdInsideGap() {
        World world = new World();
        Bird bird = world.getBird();
        bird.setY(240.0);
        world.addPipe(new PipePair(bird.getX(), 220.0, 160.0, 70.0));

        CollisionSystem collisionSystem = new CollisionSystem();

        assertFalse(collisionSystem.checkCollision(world));
    }

    @Test
    void detectsCollisionWithGround() {
        World world = new World();
        Bird bird = world.getBird();
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        bird.setY(groundY);

        CollisionSystem collisionSystem = new CollisionSystem();

        assertTrue(collisionSystem.checkCollision(world));
    }
}
