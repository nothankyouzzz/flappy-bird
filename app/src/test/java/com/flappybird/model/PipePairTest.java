package com.flappybird.model;

import org.junit.jupiter.api.Test;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PipePairTest {
    @Test
    void updateMovesPipeLeft() {
        PipePair pipe = new PipePair(200.0, 120.0, 160.0, 70.0);
        double dt = 0.5;
        pipe.update(dt);
        assertEquals(200.0 - GameConfig.PIPE_SPEED * dt, pipe.getX(), 1e-6);
    }

    @Test
    void offscreenCheckUsesRightEdge() {
        PipePair pipeOffscreen = new PipePair(-71.0, 120.0, 160.0, 70.0);
        assertTrue(pipeOffscreen.isOffscreen());

        PipePair pipeVisible = new PipePair(-70.0, 120.0, 160.0, 70.0);
        assertFalse(pipeVisible.isOffscreen());
    }
}
