package com.flappybird;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class GameView extends Canvas {
    private final Renderer renderer;
    private final GraphicsContext graphicsContext;

    public GameView(Renderer renderer) {
        super(GameConfig.WIDTH, GameConfig.HEIGHT);
        this.renderer = renderer;
        this.graphicsContext = getGraphicsContext2D();
        render();
    }

    public void render() {
        renderer.renderBackground(graphicsContext);
    }
}
