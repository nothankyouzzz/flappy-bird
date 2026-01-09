package com.flappybird;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Renderer {
    public void render(World world, GraphicsContext graphicsContext) {
        renderBackground(graphicsContext);
        renderBird(world.getBird(), graphicsContext);
    }

    private void renderBackground(GraphicsContext graphicsContext) {
        graphicsContext.setFill(Color.SKYBLUE);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
    }

    private void renderBird(Bird bird, GraphicsContext graphicsContext) {
        graphicsContext.setFill(Color.GOLD);
        graphicsContext.fillOval(bird.getX(), bird.getY(), bird.getWidth(), bird.getHeight());
        graphicsContext.setStroke(Color.DARKGOLDENROD);
        graphicsContext.strokeOval(bird.getX(), bird.getY(), bird.getWidth(), bird.getHeight());
    }
}
