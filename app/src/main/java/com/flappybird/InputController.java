package com.flappybird;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class InputController {
    private final GameEngine engine;

    public InputController(GameEngine engine) {
        this.engine = engine;
    }

    public void handleKeyPressed(KeyEvent event) {
        Command command = mapKey(event.getCode());
        if (command != null) {
            engine.enqueueCommand(command);
        }
    }

    public void handleMousePressed(MouseEvent event) {
        if (event.getButton() == MouseButton.PRIMARY) {
            engine.enqueueCommand(Command.JUMP);
        }
    }

    private Command mapKey(KeyCode code) {
        if (code == KeyCode.SPACE || code == KeyCode.UP || code == KeyCode.W) {
            return Command.JUMP;
        }
        if (code == KeyCode.R) {
            return Command.RESTART;
        }
        return null;
    }
}
