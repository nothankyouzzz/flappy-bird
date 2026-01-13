package com.flappybird.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BirdTest {
    @Test
    void jumpSetsVelocityUpwards() {
        Bird bird = new Bird(0.0, 0.0, 10.0, 10.0);
        bird.jump();
        assertEquals(-GameConfig.JUMP_STRENGTH, bird.getVelocityY(), 1e-6);
    }

    @Test
    void updateAppliesGravityToVelocityAndPosition() {
        Bird bird = new Bird(0.0, 0.0, 10.0, 10.0);
        bird.setVelocityY(0.0);
        double dt = 0.1;
        bird.update(dt);
        assertEquals(GameConfig.GRAVITY * dt, bird.getVelocityY(), 1e-6);
        assertEquals(GameConfig.GRAVITY * dt * dt, bird.getY(), 1e-6);
    }
}
