package com.flappybird.render;

import com.flappybird.model.Bird;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

class BirdRenderer {
    private static final LinearGradient BODY_GRADIENT = new LinearGradient(
            0.0,
            0.0,
            1.0,
            0.0,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, Color.web("#ffd15c")),
            new Stop(0.6, Color.web("#ffb347")));
    private static final Color BODY_STROKE = Color.web("#d18522");
    private static final Color BELLY_FILL = Color.web("#ffe28c");
    private static final Color BEAK_COLOR = Color.web("#f9971a");
    private static final Color EYE_WHITE = Color.WHITE;
    private static final Color EYE_PUPIL = Color.web("#222222");
    private static final Color WING_COLOR = Color.web("#ffb347");

    void render(Bird bird, GraphicsContext graphicsContext) {
        double cx = bird.getX() + bird.getWidth() / 2.0;
        double cy = bird.getY() + bird.getHeight() / 2.0;
        double tilt = clamp(bird.getVelocityY() * 0.05, -25.0, 35.0);

        graphicsContext.save();
        graphicsContext.translate(cx, cy);
        graphicsContext.rotate(tilt);

        graphicsContext.setFill(BODY_GRADIENT);
        graphicsContext.fillOval(-bird.getWidth() / 2.0, -bird.getHeight() / 2.0, bird.getWidth(), bird.getHeight());
        graphicsContext.setStroke(BODY_STROKE);
        graphicsContext.strokeOval(-bird.getWidth() / 2.0, -bird.getHeight() / 2.0, bird.getWidth(), bird.getHeight());

        graphicsContext.setFill(BELLY_FILL);
        graphicsContext.fillOval(-bird.getWidth() * 0.05, -bird.getHeight() * 0.2, bird.getWidth() * 0.52,
                bird.getHeight() * 0.6);

        graphicsContext.setFill(BEAK_COLOR);
        double[] beakX = { bird.getWidth() / 2.0, bird.getWidth() / 2.0 + 10.0, bird.getWidth() / 2.0 };
        double[] beakY = { -3.0, 0.0, 3.0 };
        graphicsContext.fillPolygon(beakX, beakY, 3);

        graphicsContext.setFill(EYE_WHITE);
        graphicsContext.fillOval(bird.getWidth() * 0.05, -bird.getHeight() * 0.35, 10.0, 10.0);
        graphicsContext.setFill(EYE_PUPIL);
        graphicsContext.fillOval(bird.getWidth() * 0.1, -bird.getHeight() * 0.3, 5.5, 5.5);

        graphicsContext.setFill(WING_COLOR);
        graphicsContext.fillOval(-bird.getWidth() * 0.35, 0.0, 20.0, 12.0);

        graphicsContext.restore();
    }

    private double clamp(double value, double min, double max) {
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }
}
