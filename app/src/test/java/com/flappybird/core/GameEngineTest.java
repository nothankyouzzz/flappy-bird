package com.flappybird.core;

import org.junit.jupiter.api.Test;
import com.flappybird.core.GameEngine;
import com.flappybird.core.GameState;
import com.flappybird.core.World;
import com.flappybird.data.ScoreRepository;
import com.flappybird.input.Command;
import com.flappybird.model.Bird;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class GameEngineTest {
    @Test
    void updateConsumesJumpAndAppliesClampedDelta() {
        World world = new World();
        GameEngine engine = new GameEngine(world, new InMemoryScoreRepository());
        engine.enqueueCommand(Command.START);
        engine.enqueueCommand(Command.JUMP);
        engine.update(1.0);
        double expectedVelocity = -GameConfig.JUMP_STRENGTH + GameConfig.GRAVITY * GameConfig.MAX_DT;
        assertEquals(expectedVelocity, world.getBird().getVelocityY(), 1e-6);
    }

    @Test
    void updateTriggersGameOverWhenBirdHitsGround() {
        World world = new World();
        Bird bird = world.getBird();
        bird.setY(GameConfig.HEIGHT);
        bird.setVelocityY(120.0);

        GameEngine engine = new GameEngine(world, new InMemoryScoreRepository());
        engine.enqueueCommand(Command.START);
        engine.update(0.0);

        double expectedMaxY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT - bird.getHeight();
        assertEquals(expectedMaxY, bird.getY(), 1e-6);
        assertEquals(0.0, bird.getVelocityY(), 1e-6);
        assertSame(GameState.GAME_OVER, engine.getState());
    }

    @Test
    void restartResetsWorldAndState() {
        World world = new World();
        GameEngine engine = new GameEngine(world, new InMemoryScoreRepository());
        world.addPipe(new PipePair(200.0, 120.0, 160.0, 70.0));
        engine.enqueueCommand(Command.RESTART);

        engine.update(0.0);

        assertSame(GameState.RUNNING, engine.getState());
        assertEquals(0, world.getPipes().size());
        assertEquals(GameConfig.BIRD_START_Y, world.getBird().getY(), 1e-6);
    }

    @Test
    void pauseTogglesAndStopsSimulation() {
        World world = new World();
        GameEngine engine = new GameEngine(world, new InMemoryScoreRepository());
        engine.enqueueCommand(Command.START);
        engine.update(0.0);

        engine.enqueueCommand(Command.PAUSE);
        engine.update(0.0);

        assertSame(GameState.PAUSED, engine.getState());
        double yBefore = world.getBird().getY();
        double groundBefore = world.getGroundOffsetX();

        engine.update(1.0);

        assertSame(GameState.PAUSED, engine.getState());
        assertEquals(yBefore, world.getBird().getY(), 1e-6);
        assertEquals(groundBefore, world.getGroundOffsetX(), 1e-6);

        engine.enqueueCommand(Command.PAUSE);
        engine.update(0.0);

        assertSame(GameState.RUNNING, engine.getState());
    }

    @Test
    void updateSkipsSimulationBeforeStart() {
        World world = new World();
        GameEngine engine = new GameEngine(world, new InMemoryScoreRepository());

        engine.update(1.0);

        assertSame(GameState.MENU, engine.getState());
        assertEquals(GameConfig.BIRD_START_Y, world.getBird().getY(), 1e-6);
        assertEquals(0.0, world.getGroundOffsetX(), 1e-6);
    }

    private static final class InMemoryScoreRepository extends ScoreRepository {
        private int highScore;

        @Override
        public int load() {
            return highScore;
        }

        @Override
        public void save(int highScore) {
            this.highScore = highScore;
        }
    }
}
