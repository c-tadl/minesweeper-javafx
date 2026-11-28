package com.minesweeper;

import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class NumberCell extends Cell{
    private int neighboringBombCount;

    NumberCell(MapManager manager, int size, Vector2 mapPosition)
    {
        super(manager, size, mapPosition);
    }

    @Override
    public void reveal()
    {
        super.reveal();
        if (neighboringBombCount != 0)
        {
            this.setText(String.valueOf(neighboringBombCount));
            this.setTextFill(Color.WHITE);
            this.setFont(Font.font("System", FontWeight.BOLD, 14));
        }

        if (neighboringBombCount == 0)
        {
            manager.radialClearSurroundingCells(this);
        }
    }

    public void setNeighboringBombCount()
    {
        this.neighboringBombCount = manager.getNeighboringBombCount(this);
    }

    public int getNeighboringBombCount()
    {
        return neighboringBombCount;
    }
}
