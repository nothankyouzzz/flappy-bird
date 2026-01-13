package com.flappybird.render;

import com.flappybird.core.World;
import com.flappybird.model.GameConfig;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;

class BackgroundRenderer {
    private static final double MOUNTAIN_TILE_WIDTH = 180.0;
    private static final double CLOUD_TILE_WIDTH = 200.0;
    private static final Color MOUNTAIN_BASE = Color.web("#90c7b1");
    private static final Color MOUNTAIN_HIGHLIGHT = Color.web("#b4e1cd");
    private static final Color CLOUD_FILL = Color.rgb(255, 255, 255, 0.92);
    private static final Color CLOUD_STROKE = Color.rgb(255, 255, 255, 0.82);
    private static final Color TREE_TRUNK = Color.web("#7b5132");
    private static final Color TREE_LEAF = Color.web("#5dbf68");
    private static final Color TREE_SHADOW = Color.rgb(0, 0, 0, 0.06);
    private static final LinearGradient SKY_GRADIENT = new LinearGradient(
            0.0,
            0.0,
            0.0,
            1.0,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, Color.web("#6cb7ff")),
            new Stop(0.45, Color.web("#a7ddff")),
            new Stop(1.0, Color.web("#e6f7ff")));
    private static final RadialGradient SUN_GRADIENT = new RadialGradient(
            0.0,
            0.0,
            80.0,
            96.0,
            140.0,
            false,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, Color.web("#fff9c4")),
            new Stop(0.6, Color.web("#ffd36e")),
            new Stop(1.0, Color.rgb(255, 211, 110, 0.0)));

    private final ParallaxTracker parallaxTracker = new ParallaxTracker(GameConfig.BACKGROUND_TILE_WIDTH);

    void render(World world, GraphicsContext graphicsContext) {
        double phase = parallaxTracker.update(world.getBackgroundOffsetX());
        renderSky(graphicsContext);
        renderSun(graphicsContext);
        renderMountains(graphicsContext, phase);
        renderClouds(graphicsContext, phase);
        renderTrees(graphicsContext, phase);
    }

    private void renderSky(GraphicsContext graphicsContext) {
        graphicsContext.setFill(SKY_GRADIENT);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
    }

    private void renderSun(GraphicsContext graphicsContext) {
        graphicsContext.setFill(SUN_GRADIENT);
        graphicsContext.fillOval(18.0, 24.0, 160.0, 160.0);
    }

    private void renderMountains(GraphicsContext graphicsContext, double parallaxPhase) {
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        double baseY = groundY + 8.0;
        double scaledPhase = parallaxPhase * 0.6;
        double parallaxOffset = ParallaxTracker.wrap(scaledPhase, MOUNTAIN_TILE_WIDTH);
        double x = -parallaxOffset - MOUNTAIN_TILE_WIDTH;
        long tileIndex = (long) Math.floor(scaledPhase / MOUNTAIN_TILE_WIDTH) - 1;
        while (x < GameConfig.WIDTH + MOUNTAIN_TILE_WIDTH) {
            double height = 90.0 + 16.0 * Math.floorMod(tileIndex, 3);
            drawMountain(
                    graphicsContext,
                    x,
                    baseY,
                    MOUNTAIN_TILE_WIDTH + 24.0,
                    height,
                    MOUNTAIN_BASE,
                    MOUNTAIN_HIGHLIGHT);
            x += MOUNTAIN_TILE_WIDTH;
            tileIndex++;
        }
    }

    private void renderClouds(GraphicsContext graphicsContext, double parallaxPhase) {
        double scaledPhase = parallaxPhase * 0.85;
        double parallaxOffset = ParallaxTracker.wrap(scaledPhase, CLOUD_TILE_WIDTH);
        double x = -parallaxOffset - CLOUD_TILE_WIDTH;
        long tileIndex = (long) Math.floor(scaledPhase / CLOUD_TILE_WIDTH) - 1;
        while (x < GameConfig.WIDTH + CLOUD_TILE_WIDTH) {
            double y = 54.0 + 18.0 * Math.floorMod(tileIndex, 3);
            double width = 110.0 + 10.0 * Math.floorMod(tileIndex, 2);
            drawCloud(graphicsContext, x + 12.0, y, width, 42.0);
            x += CLOUD_TILE_WIDTH;
            tileIndex++;
        }
    }

    private void renderTrees(GraphicsContext graphicsContext, double parallaxPhase) {
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        double treeBaseY = groundY + 2.0;
        double tileWidth = GameConfig.BACKGROUND_TILE_WIDTH;
        double scaledPhase = parallaxPhase * 1.1;
        double parallaxOffset = ParallaxTracker.wrap(scaledPhase, tileWidth);
        double x = -parallaxOffset - tileWidth;
        graphicsContext.setFill(TREE_SHADOW);
        graphicsContext.fillRect(0, treeBaseY + 1.0, GameConfig.WIDTH, 2.0);
        while (x < GameConfig.WIDTH + tileWidth) {
            double treeX = x + tileWidth * 0.55;
            drawTinyTree(graphicsContext, treeX, treeBaseY);
            x += tileWidth;
        }
    }

    private void drawMountain(
            GraphicsContext graphicsContext,
            double x,
            double baseY,
            double width,
            double height,
            Color baseColor,
            Color highlightColor) {
        double[] xPoints = { x, x + width * 0.5, x + width };
        double[] yPoints = { baseY, baseY - height, baseY };
        graphicsContext.setFill(baseColor);
        graphicsContext.fillPolygon(xPoints, yPoints, 3);
        graphicsContext.setStroke(Color.rgb(0, 0, 0, 0.08));
        graphicsContext.strokePolygon(xPoints, yPoints, 3);

        double[] highlightX = { x + width * 0.5, x + width * 0.35, x + width * 0.55 };
        double[] highlightY = { baseY - height, baseY - height * 0.55, baseY - height * 0.45 };
        graphicsContext.setFill(highlightColor);
        graphicsContext.fillPolygon(highlightX, highlightY, 3);
    }

    private void drawCloud(GraphicsContext graphicsContext, double x, double y, double width, double height) {
        graphicsContext.setFill(CLOUD_FILL);
        graphicsContext.fillOval(x, y + height * 0.35, width * 0.55, height * 0.65);
        graphicsContext.fillOval(x + width * 0.25, y, width * 0.5, height * 0.78);
        graphicsContext.fillOval(x + width * 0.52, y + height * 0.28, width * 0.46, height * 0.7);
        graphicsContext.setStroke(CLOUD_STROKE);
        graphicsContext.strokeOval(x, y + height * 0.35, width * 0.55, height * 0.65);
        graphicsContext.strokeOval(x + width * 0.25, y, width * 0.5, height * 0.78);
        graphicsContext.strokeOval(x + width * 0.52, y + height * 0.28, width * 0.46, height * 0.7);
    }

    private void drawTinyTree(GraphicsContext graphicsContext, double x, double baseY) {
        graphicsContext.setFill(TREE_TRUNK);
        graphicsContext.fillRect(x - 2.0, baseY - 12.0, 4.0, 12.0);
        graphicsContext.setFill(TREE_LEAF);
        graphicsContext.fillOval(x - 8.0, baseY - 22.0, 16.0, 16.0);
    }
}
