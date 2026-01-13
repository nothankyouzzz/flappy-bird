package com.flappybird.render;

import com.flappybird.core.World;
import com.flappybird.model.GameConfig;
import com.flappybird.model.PipePair;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

class PipeRenderer {
    private static final Color PIPE_STROKE = Color.web("#2f914b");
    private static final Color PIPE_HIGHLIGHT = Color.rgb(255, 255, 255, 0.18);
    private static final Color PIPE_SHADOW = Color.rgb(0, 0, 0, 0.08);
    private static final LinearGradient PIPE_BODY_GRADIENT = new LinearGradient(
            0.0,
            0.0,
            0.0,
            1.0,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, Color.web("#8bf08a")),
            new Stop(1.0, Color.web("#3fb75d")));
    private static final LinearGradient PIPE_CAP_GRADIENT = new LinearGradient(
            0.0,
            0.0,
            0.0,
            1.0,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, Color.web("#c4ffb2")),
            new Stop(1.0, Color.web("#69d37b")));

    void renderPipes(World world, GraphicsContext graphicsContext) {
        double groundY = GameConfig.HEIGHT - GameConfig.GROUND_HEIGHT;
        for (PipePair pipe : world.getPipes()) {
            double x = pipe.getX();
            double width = pipe.getWidth();
            if (x >= GameConfig.WIDTH || x + width <= 0.0) {
                continue;
            }
            double gapTop = pipe.getGapTop();
            double gapBottom = gapTop + pipe.getGapHeight();
            drawPipeSegment(graphicsContext, x, 0.0, width, gapTop, true);
            drawPipeSegment(graphicsContext, x, gapBottom, width, groundY - gapBottom, false);
        }
    }

    private void drawPipeSegment(
            GraphicsContext graphicsContext,
            double x,
            double y,
            double width,
            double height,
            boolean capAtBottom) {
        if (height <= 0.0) {
            return;
        }
        graphicsContext.setFill(PIPE_BODY_GRADIENT);
        graphicsContext.fillRect(x, y, width, height);
        graphicsContext.setStroke(PIPE_STROKE);
        graphicsContext.strokeRect(x, y, width, height);

        graphicsContext.setFill(PIPE_HIGHLIGHT);
        graphicsContext.fillRect(x + width * 0.14, y + 6.0, 8.0, height - 12.0);
        graphicsContext.setFill(PIPE_SHADOW);
        graphicsContext.fillRect(x + width - 10.0, y + 6.0, 6.0, height - 12.0);

        double lipHeight = 14.0;
        double capY = capAtBottom ? y + height - lipHeight : y;
        drawPipeCap(graphicsContext, x - 3.0, capY, width + 6.0, lipHeight);
    }

    private void drawPipeCap(GraphicsContext graphicsContext, double x, double y, double width, double height) {
        if (height <= 0.0) {
            return;
        }
        graphicsContext.setFill(PIPE_CAP_GRADIENT);
        graphicsContext.fillRoundRect(x, y, width, height, 8.0, 8.0);
        graphicsContext.setStroke(PIPE_STROKE);
        graphicsContext.strokeRoundRect(x, y, width, height, 8.0, 8.0);
    }
}
