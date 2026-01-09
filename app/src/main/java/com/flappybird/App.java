package com.flappybird;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        Renderer renderer = new Renderer();
        World world = new World();
        GameEngine engine = new GameEngine(world);
        InputController inputController = new InputController(engine);
        GameView gameView = new GameView(renderer, engine, inputController);

        Group root = new Group(gameView);
        Scene scene = new Scene(root, GameConfig.WIDTH, GameConfig.HEIGHT);

        stage.setTitle(GameConfig.TITLE);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        gameView.requestFocus();
        gameView.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
