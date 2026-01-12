package com.flappybird.input;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import com.flappybird.core.GameEngine;
import com.flappybird.core.GameState;

public class InputController {
    private final GameEngine engine;

    public InputController(GameEngine engine) {
        this.engine = engine;
    }

    public void handleKeyPressed(KeyEvent event) {
        if (engine.getState() == GameState.MENU) {
            engine.enqueueCommand(Command.START);
            if (mapKey(event.getCode()) == Command.JUMP) {
                engine.enqueueCommand(Command.JUMP);
            }
            return;
        }
        if (engine.getState() == GameState.PAUSED && event.getCode() == KeyCode.SPACE) {
            engine.enqueueCommand(Command.PAUSE);
            return;
        }
        Command command = mapKey(event.getCode());
        if (command != null) {
            engine.enqueueCommand(command);
        }
    }

    public void handleMousePressed(MouseEvent event) {
        if (event.getButton() == MouseButton.PRIMARY) {
            if (engine.getState() == GameState.MENU) {
                engine.enqueueCommand(Command.START);
            }
            engine.enqueueCommand(Command.JUMP);
        }
    }

    private Command mapKey(KeyCode code) {
        if (code == KeyCode.SPACE || code == KeyCode.UP || code == KeyCode.W) {
            return Command.JUMP;
        }
        if (code == KeyCode.ESCAPE) {
            return Command.PAUSE;
        }
        if (code == KeyCode.R) {
            return Command.RESTART;
        }
        return null;
    }
}
