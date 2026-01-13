package com.flappybird.render;

import com.flappybird.core.GameState;
import com.flappybird.core.World;
import com.flappybird.model.GameConfig;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

class OverlayRenderer {
    private static final Font SCORE_FONT = Font.font("Verdana", FontWeight.BOLD, 34);
    private static final Font HIGH_SCORE_FONT = Font.font("Verdana", FontWeight.MEDIUM, 14);
    private static final Font MENU_TITLE_FONT = Font.font("Verdana", FontWeight.BOLD, 42);
    private static final Font MENU_SUBTITLE_FONT = Font.font("Verdana", FontWeight.MEDIUM, 20);
    private static final Font PAUSE_TITLE_FONT = Font.font("Verdana", FontWeight.BOLD, 36);
    private static final Font PAUSE_SUBTITLE_FONT = Font.font("Verdana", FontWeight.MEDIUM, 18);
    private static final Font GAME_OVER_TITLE_FONT = Font.font("Verdana", FontWeight.BOLD, 40);
    private static final Font GAME_OVER_SCORE_FONT = Font.font("Verdana", FontWeight.BOLD, 22);
    private static final Font GAME_OVER_SUB_FONT = Font.font("Verdana", FontWeight.MEDIUM, 18);
    private static final Font GAME_OVER_HINT_FONT = Font.font("Verdana", FontWeight.BOLD, 18);
    private static final Color SHADOW = Color.rgb(0, 0, 0, 0.4);
    private static final Color HUD_PILL_BG = Color.rgb(0, 0, 0, 0.35);
    private static final Color HUD_TEXT = Color.rgb(255, 255, 255, 0.9);
    private static final Color OVERLAY_BACKDROP = Color.rgb(0, 0, 0, 0.35);
    private static final Color OVERLAY_PANEL = Color.rgb(0, 0, 0, 0.5);
    private static final Color GAME_OVER_DIM = Color.rgb(0, 0, 0, 0.45);
    private static final Color GAME_OVER_BAND = Color.rgb(255, 255, 255, 0.14);

    void renderHud(World world, GraphicsContext graphicsContext) {
        graphicsContext.setFill(SHADOW);
        graphicsContext.setTextAlign(TextAlignment.CENTER);
        graphicsContext.setFont(SCORE_FONT);
        graphicsContext.fillText(Integer.toString(world.getScore()), GameConfig.WIDTH / 2.0 + 2.0, 52.0);
        graphicsContext.setFill(Color.WHITE);
        graphicsContext.fillText(Integer.toString(world.getScore()), GameConfig.WIDTH / 2.0, 48.0);

        double pillWidth = 120.0;
        double pillHeight = 26.0;
        double pillX = 12.0;
        double pillY = 14.0;
        graphicsContext.setFill(HUD_PILL_BG);
        graphicsContext.fillRoundRect(pillX, pillY, pillWidth, pillHeight, 12.0, 12.0);
        graphicsContext.setFill(HUD_TEXT);
        graphicsContext.setTextAlign(TextAlignment.LEFT);
        graphicsContext.setFont(HIGH_SCORE_FONT);
        graphicsContext.fillText("High: " + world.getHighScore(), pillX + 10.0, pillY + 18.0);
    }

    void renderOverlay(GameState state, World world, GraphicsContext graphicsContext) {
        if (state == GameState.MENU) {
            renderMenuOverlay(graphicsContext);
            return;
        }
        if (state == GameState.PAUSED) {
            renderPauseOverlay(graphicsContext);
            return;
        }
        if (state == GameState.GAME_OVER) {
            renderGameOverOverlay(world, graphicsContext);
        }
    }

    private void renderGameOverOverlay(World world, GraphicsContext graphicsContext) {
        graphicsContext.setFill(GAME_OVER_DIM);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
        graphicsContext.setFill(GAME_OVER_BAND);
        graphicsContext.fillRect(0, GameConfig.HEIGHT / 2.0 - 90.0, GameConfig.WIDTH, 180.0);
        graphicsContext.setFill(OVERLAY_PANEL);
        graphicsContext.setTextAlign(TextAlignment.CENTER);
        graphicsContext.setFont(GAME_OVER_TITLE_FONT);
        graphicsContext.fillText("GAME OVER", GameConfig.WIDTH / 2.0 + 2.0, GameConfig.HEIGHT / 2.0 - 6.0);
        graphicsContext.setFill(Color.WHITE);
        graphicsContext.fillText("GAME OVER", GameConfig.WIDTH / 2.0, GameConfig.HEIGHT / 2.0 - 10.0);
        graphicsContext.setFont(GAME_OVER_SCORE_FONT);
        graphicsContext.fillText("Score: " + world.getScore(), GameConfig.WIDTH / 2.0, GameConfig.HEIGHT / 2.0 + 22.0);
        graphicsContext.setFont(GAME_OVER_SUB_FONT);
        graphicsContext.fillText(
                "High Score: " + world.getHighScore(),
                GameConfig.WIDTH / 2.0,
                GameConfig.HEIGHT / 2.0 + 48.0);
        graphicsContext.setFont(GAME_OVER_HINT_FONT);
        graphicsContext.fillText(
                "Press R or Click to Restart",
                GameConfig.WIDTH / 2.0,
                GameConfig.HEIGHT / 2.0 + 78.0);
    }

    private void renderMenuOverlay(GraphicsContext graphicsContext) {
        graphicsContext.setFill(OVERLAY_BACKDROP);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
        graphicsContext.setFill(OVERLAY_PANEL);
        graphicsContext.setTextAlign(TextAlignment.CENTER);
        graphicsContext.setFont(MENU_TITLE_FONT);
        graphicsContext.fillText("FLAPPY BIRD", GameConfig.WIDTH / 2.0 + 2.0, GameConfig.HEIGHT / 2.0 - 20.0);
        graphicsContext.setFill(Color.WHITE);
        graphicsContext.fillText("FLAPPY BIRD", GameConfig.WIDTH / 2.0, GameConfig.HEIGHT / 2.0 - 24.0);
        graphicsContext.setFont(MENU_SUBTITLE_FONT);
        graphicsContext.fillText("Press any key to start", GameConfig.WIDTH / 2.0, GameConfig.HEIGHT / 2.0 + 12.0);
    }

    private void renderPauseOverlay(GraphicsContext graphicsContext) {
        graphicsContext.setFill(OVERLAY_BACKDROP);
        graphicsContext.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
        graphicsContext.setFill(OVERLAY_PANEL);
        graphicsContext.setTextAlign(TextAlignment.CENTER);
        graphicsContext.setFont(PAUSE_TITLE_FONT);
        graphicsContext.fillText("PAUSED", GameConfig.WIDTH / 2.0 + 1.5, GameConfig.HEIGHT / 2.0 - 6.0);
        graphicsContext.setFill(Color.WHITE);
        graphicsContext.fillText("PAUSED", GameConfig.WIDTH / 2.0, GameConfig.HEIGHT / 2.0 - 8.0);
        graphicsContext.setFont(PAUSE_SUBTITLE_FONT);
        graphicsContext.fillText("Press Esc or Space to resume", GameConfig.WIDTH / 2.0,
                GameConfig.HEIGHT / 2.0 + 24.0);
    }
}
