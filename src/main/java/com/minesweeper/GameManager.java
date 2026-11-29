package com.minesweeper;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.Label;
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
    private Scene selectionScene;
    private Scene gameScene;
    private Scene winScene;
    private Scene gameOverScene;

    private boolean firstClickDone;
    private int mapDimensions, numOfBombs;

    GameManager(Stage stage)
    {
        this.stage = stage;
        loadStartScene();
    }

    public void loadStartScene()
    {
        Pane pane = new Pane();
        pane.setBackground(TextureManager.createBackground("textures/titlescreen.png", (int)WindowSettings.WINDOW_WIDTH, (int)WindowSettings.WINDOW_HEIGHT));

        // Create Button
        Button playButton = new Button();
        playButton.setPrefSize(300, 150);
        playButton.setLayoutX((WindowSettings.WINDOW_WIDTH - 300) / 2);
        playButton.setLayoutY((WindowSettings.WINDOW_HEIGHT - WindowSettings.WINDOW_HEIGHT / 3) - 75);
        playButton.setBackground(TextureManager.createBackground("textures/startbutton_1.png", 512, 256));

        playButton.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            loadSelectionScene();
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

    public void loadSelectionScene()
    {
        VBox vbox = new VBox();

        // Add slider for selecting map dimensions
        Slider mapDimensionsSlider = new Slider(8, 20, 16);
        Label mapDimensionsLabel = new Label("16");

        mapDimensions = 16;
        mapDimensionsSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            mapDimensions = newVal.intValue();
            mapDimensionsLabel.setText(String.format("%d", newVal.intValue()));
        });

        mapDimensionsSlider.setMajorTickUnit(1);
        mapDimensionsSlider.setMinorTickCount(0);
        mapDimensionsSlider.setSnapToTicks(true);

        vbox.getChildren().add(mapDimensionsSlider);
        vbox.getChildren().add(mapDimensionsLabel);

        // Add slider for selecting number of bombs
        Slider numOfBombsSlider = new Slider(1, 60, 20);
        Label numOfBombsLabel = new Label("20");

        numOfBombsSlider.setMajorTickUnit(1);
        numOfBombsSlider.setMinorTickCount(0);
        numOfBombsSlider.setSnapToTicks(true);

        numOfBombs = 20;
        numOfBombsSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            numOfBombs = newVal.intValue();
            numOfBombsLabel.setText(String.format("%d", newVal.intValue()));
        });

        vbox.getChildren().add(numOfBombsSlider);
        vbox.getChildren().add(numOfBombsLabel);

        Button nextButton = new Button();
        nextButton.setText("NEXT");
        
        nextButton.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            loadGameScene(mapDimensions, numOfBombs);
        });

        vbox.getChildren().add(nextButton);

        selectionScene = new Scene(vbox, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(selectionScene);
        stage.show();
    }

    public void loadGameScene(int mapDimensions, int numOfBombs)
    {
        this.firstClickDone = false;

        
        double margin = 20;
        double hudHeight = 40;
        
        double availableWidth = WindowSettings.WINDOW_WIDTH - (margin * 2);
        double availableHeight = WindowSettings.WINDOW_HEIGHT - (margin * 2) - hudHeight;
        double boardSize = Math.min(availableWidth, availableHeight);
        
        Label flagCounterLabel = new Label("Flags: " + numOfBombs);
        flagCounterLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        HBox topBar = new HBox(flagCounterLabel);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPrefHeight(hudHeight);

        Pane mapPane = new Pane();
        
        mapPane.setMinSize(boardSize, boardSize);
        mapPane.setPrefSize(boardSize, boardSize);
        mapPane.setMaxSize(boardSize, boardSize);

        MapManager manager = new MapManager(this, mapDimensions, numOfBombs, boardSize);
        manager.setFlagCounterLabel(flagCounterLabel);
        manager.loadMap(mapPane);

        VBox root = new VBox(10, topBar, mapPane);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(margin));
        root.setStyle("-fx-background-color: #07449e;");

        gameScene = new Scene(root, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(gameScene);
        stage.show();
    }

    public void loadWinScene()
    {
        Pane pane = new Pane();
        pane.setBackground(TextureManager.createBackground("textures/winnerscreen.png", (int)WindowSettings.WINDOW_WIDTH, (int)WindowSettings.WINDOW_HEIGHT));

        // Create Button
        Button replayButton = new Button();
        replayButton.setPrefSize(300, 150);
        replayButton.setLayoutX((WindowSettings.WINDOW_WIDTH - 300) / 2);
        replayButton.setLayoutY((WindowSettings.WINDOW_HEIGHT - WindowSettings.WINDOW_HEIGHT / 3) - 75);
        replayButton.setBackground(TextureManager.createBackground("textures/retrybutton_1.png", 512, 256));

        replayButton.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            loadStartScene();
            System.out.println("Replaying Game...");
        });

        replayButton.setOnMouseEntered(event -> 
            {
                replayButton.setBackground(TextureManager.createBackground("textures/retrybutton_2.png", 512, 256));
            }
        );

        replayButton.setOnMouseExited(event -> 
            {
                replayButton.setBackground(TextureManager.createBackground("textures/retrybutton_1.png", 512, 256));
            }
        );

        pane.getChildren().add(replayButton);
        
        winScene = new Scene(pane, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(winScene);
        stage.show();
    }

    public void loadGameOverScene()
    {
        Pane pane = new Pane();
        pane.setBackground(TextureManager.createBackground("textures/gameoverscreen.png", (int)WindowSettings.WINDOW_WIDTH, (int)WindowSettings.WINDOW_HEIGHT));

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

        gameOverScene = new Scene(pane, WindowSettings.WINDOW_WIDTH, WindowSettings.WINDOW_HEIGHT);

        stage.setScene(gameOverScene);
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
