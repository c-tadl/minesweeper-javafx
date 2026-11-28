package com.minesweeper;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.stage.Window;

public class GameManager {
    private Stage stage;

    private Scene startScene;
    private Scene gameScene;
    private boolean firstClickDone;

    GameManager(Stage stage)
    {
        this.stage = stage;
        loadStartScene();
    }

    public void loadStartScene()
    {
        Pane pane = new Pane();
        pane.setBackground(TextureManager.createBackground("textures/titlescreen.png", WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT));

        // Create Button
        Button playButton = new Button();
        playButton.setPrefSize(300, 150);
        playButton.setLayoutX((WindowSettings.WINDOW_WIDTH - 300) / 2);
        playButton.setLayoutY((WindowSettings.WINDOW_HEIGHT - WindowSettings.WINDOW_HEIGHT / 3) - 75);
        playButton.setBackground(TextureManager.createBackground("textures/startbutton_1.png", 512, 256));

        playButton.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            loadGameScene();
            System.out.println("Starting Game...");
        });

        playButton.setOnMouseEntered(event -> 
            {
                playButton.setBackground(TextureManager.createBackground("textures/startbutton_2.png", 512, 256));
            }
        );

        playButton.setOnMouseExited(event -> 
            {
                playButton.setBackground(TextureManager.createBackground("textures/startbutton_1.png", 512, 256));
            }
        );

        pane.getChildren().add(playButton);

        startScene = new Scene(pane, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(startScene);
        stage.show();
    }

    public void loadGameScene()
    {
        this.firstClickDone = false;

        Pane mapPane = new Pane();

        MapManager manager = new MapManager(this, 16, 40);
        manager.loadMap(mapPane);

        double mapWidth = manager.getMapDimensions() * (WindowSettings.WINDOW_WIDTH) / manager.getMapDimensions();
        double mapHeight = manager.getMapDimensions() * (WindowSettings.WINDOW_WIDTH) / manager.getMapDimensions();

        mapPane.setMinSize(mapWidth, mapHeight);
        mapPane.setPrefSize(mapWidth, mapHeight);
        mapPane.setMaxSize(mapWidth, mapHeight);

        StackPane root = new StackPane(mapPane);
        root.setStyle("-fx-background-color: #07449e;");

        gameScene = new Scene(root, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(gameScene);
        stage.show();
    }

    public void loadGameOverScene()
    {
        Pane pane = new Pane();
        pane.setBackground(TextureManager.createBackground("textures/gameoverscreen.png", WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT));

        // Create Button
        Button restartButton = new Button();
        restartButton.setPrefSize(300, 150);
        restartButton.setLayoutX((WindowSettings.WINDOW_WIDTH - 300) / 2);
        restartButton.setLayoutY((WindowSettings.WINDOW_HEIGHT - WindowSettings.WINDOW_HEIGHT / 3) - 75);
        restartButton.setBackground(TextureManager.createBackground("textures/retrybutton_1.png", 512, 256));

        restartButton.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            loadStartScene();
            System.out.println("Restarting Game...");
        });

        restartButton.setOnMouseEntered(event -> 
            {
                restartButton.setBackground(TextureManager.createBackground("textures/retrybutton_2.png", 512, 256));
            }
        );

        restartButton.setOnMouseExited(event -> 
            {
                restartButton.setBackground(TextureManager.createBackground("textures/retrybutton_1.png", 512, 256));
            }
        );

        pane.getChildren().add(restartButton);

        startScene = new Scene(pane, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(startScene);
        stage.show();
    }

    public void setFirstClickStatus(boolean firstClickDone)
    {
        this.firstClickDone = firstClickDone;
    }

    public boolean getFirstClickStatus()
    {
        return firstClickDone;
    }
}
