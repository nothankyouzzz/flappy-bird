package com.flappybird.model;

import com.flappybird.model.GameConfig;

public class Bird {
    private final double width;
    private final double height;
    private final double startX;
    private final double startY;
    private double x;
    private double y;
    private double velocityY;

    public Bird(double startX, double startY, double width, double height) {
        this.startX = startX;
        this.startY = startY;
        this.width = width;
        this.height = height;
        reset();
    }

    public void reset() {
        this.x = startX;
        this.y = startY;
        this.velocityY = 0.0;
    }

    public void update(double dt) {
        velocityY += GameConfig.GRAVITY * dt;
        y += velocityY * dt;
    }

    public void jump() {
        velocityY = -GameConfig.JUMP_STRENGTH;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVelocityY() {
        return velocityY;
    }

    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
