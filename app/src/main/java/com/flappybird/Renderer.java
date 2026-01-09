package com.flappybird;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Renderer {
    public void renderBackground(GraphicsContext graphicsContext) {
        graphicsContext.setFill(Color.SKYBLUE);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
    }
}
