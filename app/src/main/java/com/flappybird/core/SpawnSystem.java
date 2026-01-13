package com.flappybird.core;

import java.util.Random;

import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

public class SpawnSystem {
    private final Random random;
    private double timer;

    public SpawnSystem() {
        this(new Random());
    }

    public SpawnSystem(Random random) {
        this.random = random;
    }

    public void update(double dt, World world) {
        timer += dt;
        while (timer >= GameConfig.PIPE_SPAWN_INTERVAL) {
            timer -= GameConfig.PIPE_SPAWN_INTERVAL;
            spawnPipe(world);
        }
    }

    public void reset() {
        timer = 0.0;
    }

    private void spawnPipe(World world) {
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        double gapHeight = GameConfig.PIPE_GAP;
        double minGapTop = GameConfig.PIPE_MIN_HEIGHT;
        double maxGapTop = groundY - gapHeight - GameConfig.PIPE_MIN_HEIGHT;
        if (maxGapTop < minGapTop) {
            maxGapTop = minGapTop;
        }
        double gapTop = minGapTop + random.nextDouble() * (maxGapTop - minGapTop);
        double startX = GameConfig.WIDTH + GameConfig.PIPE_WIDTH;
        world.addPipe(new PipePair(startX, gapTop, gapHeight, GameConfig.PIPE_WIDTH));
    }
}
