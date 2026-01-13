package com.flappybird.render;

import com.flappybird.model.GameConfig;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

class GroundRenderer {
    private static final Color GRASS_TOP = Color.web("#78c96c");
    private static final Color GRASS_HIGHLIGHT = Color.rgb(255, 255, 255, 0.08);
    private static final Color STRIPES_A = Color.rgb(194, 139, 87);
    private static final Color STRIPES_B = Color.rgb(179, 125, 76);
    private static final Color PEBBLE_LIGHT = Color.rgb(255, 255, 255, 0.16);
    private static final Color PEBBLE_SHADOW = Color.rgb(0, 0, 0, 0.08);
    private static final double PEBBLE_SPACING = 36.0;
    private static final LinearGradient SOIL_GRADIENT = new LinearGradient(
            0.0,
            0.0,
            0.0,
            1.0,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, Color.web("#d6b47a")),
            new Stop(0.45, Color.web("#c59563")),
            new Stop(1.0, Color.web("#a8703f")));

    private final ParallaxTracker groundTracker = new ParallaxTracker(GameConfig.GROUND_TILE_WIDTH);

    void render(double groundOffset, GraphicsContext graphicsContext) {
        double phase = groundTracker.update(groundOffset);
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        graphicsContext.setFill(SOIL_GRADIENT);
        graphicsContext.fillRect(0, groundY, GameConfig.WIDTH, GameConfig.GROUND_HEIGHT);
        graphicsContext.setFill(GRASS_TOP);
        graphicsContext.fillRect(0, groundY, GameConfig.WIDTH, 14.0);
        graphicsContext.setFill(GRASS_HIGHLIGHT);
        graphicsContext.fillRect(0, groundY + 2.0, GameConfig.WIDTH, 10.0);

        drawScrollingStrips(
                graphicsContext,
                phase,
                groundY + 12.0,
                GameConfig.GROUND_HEIGHT - 12.0,
                GameConfig.GROUND_TILE_WIDTH,
                STRIPES_A,
                STRIPES_B);
        drawPebbles(graphicsContext, phase, groundY);
    }

    private void drawScrollingStrips(
            GraphicsContext graphicsContext,
            double phase,
            double y,
            double height,
            double tileWidth,
            Color colorA,
            Color colorB) {
        double parallaxOffset = ParallaxTracker.wrap(phase, tileWidth);
        double x = -parallaxOffset - tileWidth;
        long tileIndex = (long) Math.floor(phase / tileWidth) - 1;
        while (x < GameConfig.WIDTH) {
            boolean useA = (tileIndex & 1L) == 0L;
            graphicsContext.setFill(useA ? colorA : colorB);
            graphicsContext.fillRect(x, y, tileWidth, height);
            x += tileWidth;
            tileIndex++;
        }
    }

    private void drawPebbles(GraphicsContext graphicsContext, double phase, double groundY) {
        double pebbleOffset = ParallaxTracker.wrap(phase, PEBBLE_SPACING);
        double pebbleX = -pebbleOffset - 12.0;
        double pebbleY = groundY + GameConfig.GROUND_HEIGHT - 18.0;
        while (pebbleX < GameConfig.WIDTH + 24.0) {
            graphicsContext.setFill(PEBBLE_LIGHT);
            graphicsContext.fillOval(pebbleX, pebbleY, 8.0, 8.0);
            graphicsContext.setFill(PEBBLE_SHADOW);
            graphicsContext.fillOval(pebbleX + 2.0, pebbleY + 3.0, 5.0, 5.0);
            pebbleX += PEBBLE_SPACING;
        }
    }
}
