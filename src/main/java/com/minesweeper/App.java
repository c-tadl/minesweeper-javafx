package com.minesweeper;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Pixel Sweeper");
        stage.setResizable(false);
        GameManager gameManager = new GameManager(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }

}