package com.minesweeper;

import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;

public abstract class Cell extends Button {
    MapManager manager;

    private boolean isRevealed = false;
    private boolean isFlagged = false;
    protected boolean hasBomb;

    float size;
    Vector2 mapPosition;
    Vector2f windowPosition;

    Background forestTexture;

    Cell(MapManager manager, float size, Vector2 mapPosition)
    {
        this.manager = manager;

        this.size = size;
        this.setPrefSize(size, size);

        this.mapPosition = mapPosition;
        windowPosition = new Vector2f(mapPosition.x * size, mapPosition.y * size);

        this.setLayoutX(windowPosition.x);
        this.setLayoutY(windowPosition.y);

        this.forestTexture = manager.getTextureFromTextureMap(mapPosition.x, mapPosition.y);
        this.setBackground(forestTexture);

        this.addEventHandler(MouseEvent.MOUSE_CLICKED, event ->
            {
                if (!isRevealed)
                {
                    if (event.getButton() == MouseButton.PRIMARY && !isFlagged)
                    {
                        if (manager.getGameManager().getFirstClickStatus() == false)
                        {
                            manager.fillMapWithBombsFromLayout(manager.generateBombLayout(mapPosition.x, mapPosition.y));
                            manager.getGameManager().setFirstClickStatus(true);
                        }
                        reveal();
                    }
                    else if (event.getButton() == MouseButton.SECONDARY && manager.getGameManager().getFirstClickStatus())
                    {
                        flag();
                    }
                }
            }
        );

        this.setOnMouseEntered(event -> 
            {
                if (!isRevealed)
                {
                    this.setCursor(Cursor.HAND);
                    this.setStyle(
                        "-fx-border-color: darkgreen;" + 
                        "-fx-border-width: 2px;" +
                        "-fx-border-radius: 2px;"
                    );
                }
            }
        );

        this.setOnMouseExited(event -> 
            {
                this.setCursor(Cursor.CLOSED_HAND);
                this.setStyle(
                    "-fx-border-color: transparent;"
                );
            }
        );
    }

    public void updateSize(int size)
    {
        this.setPrefSize(size, size);
    }

    public void updatePosition(int x, int y)
    {
        mapPosition.x = x;
        mapPosition.y = y;

        windowPosition = new Vector2f(mapPosition.x * size, mapPosition.y * size);

        this.setLayoutX(windowPosition.x);
        this.setLayoutY(windowPosition.y);
    }

    public void reveal()
    {
        isRevealed = true;
        this.setBackground(TextureManager.dirt_tex);
        System.out.println("Revealed, (" + mapPosition.x + ", " + mapPosition.y + ")");
    }

    public void flag()
    {
        if(!isFlagged && manager.numOfRemainingFlags != 0)
        {   
            isFlagged = true;
            this.setBackground(TextureManager.createBackgroundFlag(forestTexture));
            System.out.println("Flagged, (" + mapPosition.x + ", " + mapPosition.y + ")");
            manager.numOfRemainingFlags--;
        }
        else if (isFlagged)
        {
            isFlagged = false;
            this.setBackground(forestTexture);
            System.out.println("Unflagged, (" + mapPosition.x + ", " + mapPosition.y + ")");
            manager.numOfRemainingFlags++;
        }
        manager.updateFlagCounter();
    }

    public boolean getRevealedStatus()
    {
        return this.isRevealed;
    }

    public boolean getBombStatus()
    {
        return this.hasBomb;
    }

    public boolean getFlagStatus()
    {
        return this.isFlagged;
    }
}
