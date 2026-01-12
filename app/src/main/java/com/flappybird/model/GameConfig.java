package com.flappybird.model;

public final class GameConfig {
    public static final int WIDTH = 480;
    public static final int HEIGHT = 640;
    public static final String TITLE = "Flappy Bird";
    public static final double GRAVITY = 1600.0;
    public static final double JUMP_STRENGTH = 500.0;
    public static final double MAX_DT = 1.0 / 30.0;
    public static final double BIRD_WIDTH = 34.0;
    public static final double BIRD_HEIGHT = 24.0;
    public static final double BIRD_START_X = WIDTH * 0.25;
    public static final double BIRD_START_Y = HEIGHT * 0.5;
    public static final double GROUND_HEIGHT = 96.0;
    public static final double GROUND_SCROLL_SPEED = 180.0;
    public static final double GROUND_TILE_WIDTH = 48.0;
    public static final double BACKGROUND_SCROLL_SPEED = 40.0;
    public static final double BACKGROUND_TILE_WIDTH = 160.0;
    public static final double BACKGROUND_LAYER_HEIGHT = 80.0;
    public static final double BACKGROUND_LAYER_Y = 80.0;
    public static final double PIPE_WIDTH = 70.0;
    public static final double PIPE_GAP = 160.0;
    public static final double PIPE_SPEED = 180.0;
    public static final double PIPE_SPAWN_INTERVAL = 1.4;
    public static final double PIPE_MIN_HEIGHT = 60.0;

    private GameConfig() {
    }
}
