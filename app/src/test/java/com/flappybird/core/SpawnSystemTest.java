package com.flappybird.core;

import org.junit.jupiter.api.Test;

import java.util.Random;
import com.flappybird.core.SpawnSystem;
import com.flappybird.core.World;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpawnSystemTest {
    @Test
    void updateSpawnsPipesAtInterval() {
        World world = new World();
        SpawnSystem spawnSystem = new SpawnSystem(new FixedRandom(0.5));

        double dt = GameConfig.PIPE_SPAWN_INTERVAL * 2.5;
        spawnSystem.update(dt, world);

        assertEquals(2, world.getPipes().size());
        PipePair pipe = world.getPipes().get(0);
        assertEquals(GameConfig.WIDTH + GameConfig.PIPE_WIDTH, pipe.getX(), 1e-6);

        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        double minGapTop = GameConfig.PIPE_MIN_HEIGHT;
        double maxGapTop = groundY - GameConfig.PIPE_GAP - GameConfig.PIPE_MIN_HEIGHT;
        if (maxGapTop < minGapTop) {
            maxGapTop = minGapTop;
        }
        double expectedGapTop = minGapTop + 0.5 * (maxGapTop - minGapTop);
        assertEquals(expectedGapTop, pipe.getGapTop(), 1e-6);
    }

    private static final class FixedRandom extends Random {
        private final double fixedValue;

        private FixedRandom(double fixedValue) {
            this.fixedValue = fixedValue;
        }

        @Override
        public double nextDouble() {
            return fixedValue;
        }
    }
}
