package com.flappybird;

import java.util.ArrayDeque;
import java.util.Queue;

public class GameEngine {
    private final World world;
    private final Queue<Command> commandQueue;
    private final SpawnSystem spawnSystem;
    private final CollisionSystem collisionSystem;
    private GameState state;

    public GameEngine(World world) {
        this.world = world;
        this.commandQueue = new ArrayDeque<>();
        this.spawnSystem = new SpawnSystem();
        this.collisionSystem = new CollisionSystem();
        this.state = GameState.RUNNING;
    }

    public void enqueueCommand(Command command) {
        if (command != null) {
            commandQueue.offer(command);
        }
    }

    public void update(double dt) {
        boolean restarted = consumeCommands();
        if (restarted || state != GameState.RUNNING) {
            return;
        }
        double clampedDt = Math.min(dt, GameConfig.MAX_DT);
        world.getBird().update(clampedDt);
        world.advanceScrolling(clampedDt);
        spawnSystem.update(clampedDt, world);
        world.updatePipes(clampedDt);
        if (collisionSystem.checkCollision(world)) {
            state = GameState.GAME_OVER;
            clampBirdToBounds();
        }
    }

    public World getWorld() {
        return world;
    }

    public GameState getState() {
        return state;
    }

    private boolean consumeCommands() {
        boolean restarted = false;
        while (!commandQueue.isEmpty()) {
            Command command = commandQueue.poll();
            if (command == Command.RESTART || (command == Command.JUMP && state == GameState.GAME_OVER)) {
                restartGame();
                restarted = true;
            } else if (command == Command.JUMP && state == GameState.RUNNING) {
                world.getBird().jump();
            }
        }
        return restarted;
    }

    private void restartGame() {
        world.reset();
        spawnSystem.reset();
        state = GameState.RUNNING;
    }

    private void clampBirdToBounds() {
        Bird bird = world.getBird();
        double minY = 0.0;
        double maxY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT - bird.getHeight();
        if (bird.getY() < minY) {
            bird.setY(minY);
            bird.setVelocityY(0.0);
        } else if (bird.getY() > maxY) {
            bird.setY(maxY);
            bird.setVelocityY(0.0);
        }
    }
}
