package com.flappybird.app;

import com.flappybird.core.GameEngine;
import com.flappybird.input.InputController;
import com.flappybird.model.GameConfig;
import com.flappybird.render.Renderer;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class GameView extends Canvas {
    private static final double FIXED_STEP_SECONDS = Math.min(GameConfig.MAX_DT, 1.0 / 60.0);
    private static final double MAX_ACCUMULATED_TIME = 0.25;

    private final Renderer renderer;
    private final GameEngine engine;
    private final InputController inputController;
    private final GraphicsContext graphicsContext;
    private AnimationTimer timer;
    private double accumulator;

    public GameView(Renderer renderer, GameEngine engine, InputController inputController) {
        super(GameConfig.WIDTH, GameConfig.HEIGHT);
        this.renderer = renderer;
        this.engine = engine;
        this.inputController = inputController;
        this.graphicsContext = getGraphicsContext2D();
        setFocusTraversable(true);
        registerInputHandlers();
        render();
    }

    public void start() {
        if (timer != null) {
            return;
        }
        timer = new AnimationTimer() {
            private long lastNow = 0;

            @Override
            public void handle(long now) {
                if (lastNow == 0) {
                    lastNow = now;
                    return;
                }
                double frameSeconds = (now - lastNow) / 1_000_000_000.0;
                lastNow = now;
                accumulator = Math.min(accumulator + frameSeconds, MAX_ACCUMULATED_TIME);

                int steps = 0;
                while (accumulator >= FIXED_STEP_SECONDS) {
                    engine.update(FIXED_STEP_SECONDS);
                    accumulator -= FIXED_STEP_SECONDS;
                    steps++;
                    if (steps > 12) {
                        // Avoid spiraling on long stalls; drop extra accumulated time.
                        accumulator = 0.0;
                        break;
                    }
                }
                render();
            }
        };
        timer.start();
    }

    public void stopLoop() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }

    private void registerInputHandlers() {
        setOnKeyPressed(this::handleKeyPressed);
        setOnMousePressed(this::handleMousePressed);
    }

    private void handleKeyPressed(KeyEvent event) {
        inputController.handleKeyPressed(event);
    }

    private void handleMousePressed(MouseEvent event) {
        requestFocus();
        inputController.handleMousePressed(event);
    }

    private void render() {
        renderer.render(engine.getWorld(), engine.getState(), graphicsContext);
    }
}
