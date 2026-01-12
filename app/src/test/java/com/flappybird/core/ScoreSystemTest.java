package com.flappybird.core;

import org.junit.jupiter.api.Test;
import com.flappybird.core.ScoreSystem;
import com.flappybird.core.World;
import com.flappybird.model.Bird;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScoreSystemTest {
    @Test
    void updateIncrementsScoreWhenBirdPassesPipeCenter() {
        World world = new World();
        Bird bird = world.getBird();
        double birdCenterX = bird.getX() + bird.getWidth() / 2.0;
        double pipeX = birdCenterX - GameConfig.PIPE_WIDTH;
        world.addPipe(new PipePair(pipeX, 120.0, 160.0, GameConfig.PIPE_WIDTH));

        ScoreSystem scoreSystem = new ScoreSystem();
        scoreSystem.update(world);

        assertEquals(1, world.getScore());
        assertEquals(1, world.getHighScore());
        assertTrue(world.getPipes().get(0).isScored());
    }

    @Test
    void updateDoesNotDoubleCountPipe() {
        World world = new World();
        Bird bird = world.getBird();
        double birdCenterX = bird.getX() + bird.getWidth() / 2.0;
        double pipeX = birdCenterX - GameConfig.PIPE_WIDTH;
        world.addPipe(new PipePair(pipeX, 120.0, 160.0, GameConfig.PIPE_WIDTH));

        ScoreSystem scoreSystem = new ScoreSystem();
        scoreSystem.update(world);
        scoreSystem.update(world);

        assertEquals(1, world.getScore());
    }
}
