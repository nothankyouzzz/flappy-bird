package com.flappybird;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Renderer {
    public void render(World world, GraphicsContext graphicsContext) {
        renderBackground(graphicsContext);
        renderBackgroundLayer(world.getBackgroundOffsetX(), graphicsContext);
        renderPipes(world, graphicsContext);
        renderBird(world.getBird(), graphicsContext);
        renderGround(world.getGroundOffsetX(), graphicsContext);
    }

    private void renderBackground(GraphicsContext graphicsContext) {
        graphicsContext.setFill(Color.SKYBLUE);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
    }

    private void renderBackgroundLayer(double offsetX, GraphicsContext graphicsContext) {
        double y = GameConfig.BACKGROUND_LAYER_Y;
        double height = GameConfig.BACKGROUND_LAYER_HEIGHT;
        double tileWidth = GameConfig.BACKGROUND_TILE_WIDTH;
        drawScrollingStrips(
            graphicsContext,
            offsetX,
            y,
            height,
            tileWidth,
            Color.web("#C7E9FF"),
            Color.web("#D9F2FF")
        );
    }

    private void renderBird(Bird bird, GraphicsContext graphicsContext) {
        graphicsContext.setFill(Color.GOLD);
        graphicsContext.fillOval(bird.getX(), bird.getY(), bird.getWidth(), bird.getHeight());
        graphicsContext.setStroke(Color.DARKGOLDENROD);
        graphicsContext.strokeOval(bird.getX(), bird.getY(), bird.getWidth(), bird.getHeight());
    }

    private void renderPipes(World world, GraphicsContext graphicsContext) {
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        for (PipePair pipe : world.getPipes()) {
            double x = pipe.getX();
            double width = pipe.getWidth();
            double gapTop = pipe.getGapTop();
            double gapBottom = gapTop + pipe.getGapHeight();
            drawPipeSegment(graphicsContext, x, 0.0, width, gapTop);
            drawPipeSegment(graphicsContext, x, gapBottom, width, groundY - gapBottom);
        }
    }

    private void drawPipeSegment(
        GraphicsContext graphicsContext,
        double x,
        double y,
        double width,
        double height
    ) {
        if (height <= 0.0) {
            return;
        }
        graphicsContext.setFill(Color.FORESTGREEN);
        graphicsContext.fillRect(x, y, width, height);
        graphicsContext.setStroke(Color.DARKGREEN);
        graphicsContext.strokeRect(x, y, width, height);
    }

    private void renderGround(double offsetX, GraphicsContext graphicsContext) {
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        graphicsContext.setFill(Color.SANDYBROWN);
        graphicsContext.fillRect(0, groundY, GameConfig.WIDTH, GameConfig.GROUND_HEIGHT);
        graphicsContext.setFill(Color.FORESTGREEN);
        graphicsContext.fillRect(0, groundY, GameConfig.WIDTH, 12.0);
        drawScrollingStrips(
            graphicsContext,
            offsetX,
            groundY + 12.0,
            GameConfig.GROUND_HEIGHT - 12.0,
            GameConfig.GROUND_TILE_WIDTH,
            Color.rgb(194, 139, 87),
            Color.rgb(179, 125, 76)
        );
    }

    private void drawScrollingStrips(
        GraphicsContext graphicsContext,
        double offsetX,
        double y,
        double height,
        double tileWidth,
        Color colorA,
        Color colorB
    ) {
        double x = -offsetX;
        boolean toggle = false;
        while (x < GameConfig.WIDTH) {
            graphicsContext.setFill(toggle ? colorA : colorB);
            graphicsContext.fillRect(x, y, tileWidth, height);
            x += tileWidth;
            toggle = !toggle;
        }
    }
}
