package com.flappybird.render;

import com.flappybird.core.GameState;
import com.flappybird.core.World;

import javafx.scene.canvas.GraphicsContext;

public class Renderer {
    private final BackgroundRenderer backgroundRenderer;
    private final GroundRenderer groundRenderer;
    private final PipeRenderer pipeRenderer;
    private final BirdRenderer birdRenderer;
    private final OverlayRenderer overlayRenderer;

    public Renderer() {
        this.backgroundRenderer = new BackgroundRenderer();
        this.groundRenderer = new GroundRenderer();
        this.pipeRenderer = new PipeRenderer();
        this.birdRenderer = new BirdRenderer();
        this.overlayRenderer = new OverlayRenderer();
    }

    public void render(World world, GameState state, GraphicsContext graphicsContext) {
        backgroundRenderer.render(world, graphicsContext);
        pipeRenderer.renderPipes(world, graphicsContext);
        birdRenderer.render(world.getBird(), graphicsContext);
        groundRenderer.render(world.getGroundOffsetX(), graphicsContext);
        overlayRenderer.renderHud(world, graphicsContext);
        overlayRenderer.renderOverlay(state, world, graphicsContext);
    }
}
