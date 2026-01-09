package com.flappybird;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class GameView extends Canvas {
    private final Renderer renderer;
    private final GameEngine engine;
    private final InputController inputController;
    private final GraphicsContext graphicsContext;
    private AnimationTimer timer;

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
                double dt = (now - lastNow) / 1_000_000_000.0;
                lastNow = now;
                engine.update(dt);
                render();
            }
        };
        timer.start();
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
