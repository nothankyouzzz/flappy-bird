package com.flappybird;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        Renderer renderer = new Renderer();
        GameView gameView = new GameView(renderer);

        Group root = new Group(gameView);
        Scene scene = new Scene(root, GameConfig.WIDTH, GameConfig.HEIGHT);

        stage.setTitle(GameConfig.TITLE);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
