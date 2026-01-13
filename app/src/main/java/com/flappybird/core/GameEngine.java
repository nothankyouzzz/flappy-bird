package com.flappybird.core;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

import com.flappybird.data.ScoreRepository;
import com.flappybird.input.Command;
import com.flappybird.model.Bird;
import com.flappybird.model.GameConfig;

public class GameEngine {
    private final World world;
    private final Queue<Command> commandQueue;
    private final SpawnSystem spawnSystem;
    private final CollisionSystem collisionSystem;
    private final ScoreSystem scoreSystem;
    private final ScoreRepository scoreRepository;
    private final ExecutorService ioExecutor;
    private int savedHighScore;
    private GameState state;

    public GameEngine(World world) {
        this(world, new ScoreRepository());
    }

    public GameEngine(World world, ScoreRepository scoreRepository) {
        this.world = world;
        this.commandQueue = new ArrayDeque<>();
        this.spawnSystem = new SpawnSystem();
        this.collisionSystem = new CollisionSystem();
        this.scoreSystem = new ScoreSystem();
        this.scoreRepository = scoreRepository == null ? new ScoreRepository() : scoreRepository;
        this.ioExecutor = Executors.newSingleThreadExecutor(runnable -> {
            Thread thread = new Thread(runnable, "flappy-score-io");
            thread.setDaemon(true);
            return thread;
        });
        this.state = GameState.MENU;
        this.savedHighScore = this.scoreRepository.load();
        this.world.setHighScore(savedHighScore);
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
            persistHighScoreIfNeeded();
            return;
        }
        scoreSystem.update(world);
        world.removeOffscreenPipes();
    }

    public World getWorld() {
        return world;
    }

    public GameState getState() {
        return state;
    }

    public void shutdown() {
        if (savedHighScore > 0) {
            submitHighScoreSave(savedHighScore);
        }
        ioExecutor.shutdown();
        try {
            ioExecutor.awaitTermination(200, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean consumeCommands() {
        boolean restarted = false;
        while (!commandQueue.isEmpty()) {
            Command command = commandQueue.poll();
            switch (state) {
                case MENU:
                    restarted |= handleMenuCommand(command);
                    break;
                case RUNNING:
                    restarted |= handleRunningCommand(command);
                    break;
                case PAUSED:
                    restarted |= handlePausedCommand(command);
                    break;
                case GAME_OVER:
                    restarted |= handleGameOverCommand(command);
                    break;
                default:
                    break;
            }
        }
        return restarted;
    }

    private boolean handleMenuCommand(Command command) {
        if (command == Command.START) {
            state = GameState.RUNNING;
            return false;
        }
        if (command == Command.JUMP) {
            state = GameState.RUNNING;
            world.getBird().jump();
            return false;
        }
        if (command == Command.RESTART) {
            restartGame();
            return true;
        }
        return false;
    }

    private boolean handleRunningCommand(Command command) {
        if (command == Command.PAUSE) {
            state = GameState.PAUSED;
            return false;
        }
        if (command == Command.RESTART) {
            restartGame();
            return true;
        }
        if (command == Command.JUMP) {
            world.getBird().jump();
            return false;
        }
        return false;
    }

    private boolean handlePausedCommand(Command command) {
        if (command == Command.PAUSE) {
            state = GameState.RUNNING;
            return false;
        }
        if (command == Command.RESTART) {
            restartGame();
            return true;
        }
        return false;
    }

    private boolean handleGameOverCommand(Command command) {
        if (command == Command.JUMP || command == Command.RESTART) {
            restartGame();
            return true;
        }
        return false;
    }

    private void restartGame() {
        world.reset();
        spawnSystem.reset();
        state = GameState.RUNNING;
    }

    private void persistHighScoreIfNeeded() {
        int highScore = world.getHighScore();
        if (highScore > savedHighScore) {
            savedHighScore = highScore;
            submitHighScoreSave(highScore);
        }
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

    private void submitHighScoreSave(int highScore) {
        try {
            ioExecutor.execute(() -> scoreRepository.save(highScore));
        } catch (RejectedExecutionException ex) {
            scoreRepository.save(highScore);
        }
    }
}
