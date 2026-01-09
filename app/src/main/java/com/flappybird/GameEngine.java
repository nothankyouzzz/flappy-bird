package com.flappybird;

import java.util.ArrayDeque;
import java.util.Queue;

public class GameEngine {
    private final World world;
    private final Queue<Command> commandQueue;
    private final SpawnSystem spawnSystem;
    private GameState state;

    public GameEngine(World world) {
        this.world = world;
        this.commandQueue = new ArrayDeque<>();
        this.spawnSystem = new SpawnSystem();
        this.state = GameState.RUNNING;
    }

    public void enqueueCommand(Command command) {
        if (command != null) {
            commandQueue.offer(command);
        }
    }

    public void update(double dt) {
        consumeCommands();
        if (state != GameState.RUNNING) {
            return;
        }
        double clampedDt = Math.min(dt, GameConfig.MAX_DT);
        world.getBird().update(clampedDt);
        world.advanceScrolling(clampedDt);
        spawnSystem.update(clampedDt, world);
        world.updatePipes(clampedDt);
        keepBirdInBounds();
    }

    public World getWorld() {
        return world;
    }

    public GameState getState() {
        return state;
    }

    private void consumeCommands() {
        while (!commandQueue.isEmpty()) {
            Command command = commandQueue.poll();
            if (command == Command.JUMP && state == GameState.RUNNING) {
                world.getBird().jump();
            }
        }
    }

    private void keepBirdInBounds() {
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
