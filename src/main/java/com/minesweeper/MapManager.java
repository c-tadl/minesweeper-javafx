package com.minesweeper;

import java.util.Random;

import javafx.scene.layout.*;
import javafx.scene.control.Label;

public class MapManager {
    private GameManager gameManager;
    private Pane root;
    private Label flagCounterLabel;

    private int mapDimensions;
    private float cellSize;
    protected int numOfBombs;
    protected int numOfRemainingFlags;
    protected int numOfFlaggedBombs;
    protected int numOfNumberCellsUnrevealed;
    private Background[][] textureMap;
    private Cell[][] map;

    MapManager(GameManager gameManager, int mapDimensions, int numOfBombs, double boardSize)
    {
        this.gameManager = gameManager;

        this.mapDimensions = mapDimensions;
        this.cellSize = (float) (boardSize / mapDimensions);
        this.numOfBombs = numOfBombs;
        this.numOfRemainingFlags = numOfBombs;
        this.numOfFlaggedBombs = 0;
        this.numOfNumberCellsUnrevealed = (mapDimensions * mapDimensions) - numOfBombs;

        this.generateTextureMap();
        this.initializeEmptyMap();
    }

    public void generateTextureMap()
    {
        textureMap = new Background[mapDimensions][mapDimensions];

        for (int i = 0; i <= mapDimensions - 1; i++)
        {

            for (int j = 0; j <= mapDimensions - 1; j++)
            {
                textureMap[i][j] = TextureManager.getRandomForestTex();
            }
        }
    }

    public void initializeEmptyMap()
    {
        map = new Cell[mapDimensions][mapDimensions];

        for (int i = 0; i <= mapDimensions - 1; i++)
        {

            for (int j = 0; j <= mapDimensions - 1; j++)
            {
                map[i][j] = new NumberCell(this, this.cellSize,  new Vector2(i, j));
            }
        }
    }

    public int[][] generateBombLayout(int safeRow, int safeCol)
    {
        int map_layout[][] = new int[mapDimensions][mapDimensions]; // all 0's
        int remainingBombs = numOfBombs;

        Random random = new Random();
        while (remainingBombs != 0)
        {
            int randX = random.nextInt(mapDimensions);
            int randY = random.nextInt(mapDimensions);

            if (Math.abs(randX - safeRow) <= 1 && Math.abs(randY - safeCol) <= 1) {
                continue;
            }

            if (map_layout[randX][randY] != 1)
            {
                map_layout[randX][randY] = 1;
                remainingBombs--;
            }
            else
            {
                continue;
            }
        }

        // Print Layout to Console
        for (int i = 0; i <= mapDimensions - 1; i++)
        {
            for (int j = 0; j <= mapDimensions - 1; j++)
            {
                System.out.printf("%2d", map_layout[i][j]);
            }
            System.out.print("\n");
        }

        return map_layout;
    }

    public void fillMapWithBombsFromLayout(int[][] array)
    {
        for (int i = 0; i <= mapDimensions - 1; i++)
        {
            for (int j = 0; j <= mapDimensions - 1; j++)
            {
                if (array[i][j] == 1)
                {
                    map[i][j] = new BombCell(this, this.cellSize, new Vector2(i, j));
                }
            }
        }

        // Set radial bomb counts for number cells
        for (int i = 0; i < mapDimensions; i++)
        {
            for (int j = 0; j < mapDimensions; j++)
            {
                if (map[i][j] instanceof NumberCell)
                {
                    ((NumberCell)map[i][j]).setNeighboringBombCount();
                }
            }
        }

        root.getChildren().clear();
        loadMap(root);
    }

    public void loadMap(Pane root)
    {
        this.root = root;
        for (int i = 0; i < mapDimensions; i++)
        {
            for (int j = 0; j < mapDimensions; j++)
            {
                root.getChildren().add(map[i][j]);
            }
        }
    }

    public void radialClearSurroundingCells(NumberCell cell)
    {
        int row = cell.mapPosition.x;
        int col = cell.mapPosition.y;
        for (int dRow = -1; dRow <= 1; dRow++) {
        for (int dCol = -1; dCol <= 1; dCol++) {
            if (dRow == 0 && dCol == 0) {
                continue;
            }

            int neighborRow = row + dRow;
            int neighborCol = col + dCol;

            if (neighborRow >= 0 && neighborRow < map.length &&
                neighborCol >= 0 && neighborCol < map[0].length) {

                Cell neighbor = map[neighborRow][neighborCol];

                if (neighbor instanceof NumberCell && !neighbor.getRevealedStatus() && !neighbor.getFlagStatus()) {
                    neighbor.reveal(); 
                }
            }
        }
    }
    }

    public int getNeighboringBombCount(Cell cell)
    {
        int count = 0;

        int x = cell.mapPosition.x;
        int y = cell.mapPosition.y;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                
                if (i == 0 && j == 0) {
                    continue;
                }

                int checkX = x + i;
                int checkY = y + j;

                if (checkX >= 0 && checkX < map.length && checkY >= 0 && checkY < map[0].length) {
                    if (map[checkX][checkY].getBombStatus() == true) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public void setFlagCounterLabel(Label label)
    {
        this.flagCounterLabel = label;
        updateFlagCounter();
    }

    public void updateFlagCounter()
    {
        if (flagCounterLabel != null)
        {
            flagCounterLabel.setText("Flags: " + numOfRemainingFlags);
        }
}

    public Background getTextureFromTextureMap(int x, int y)
    {
        return textureMap[x][y];
    }

    public int getMapDimensions()
    {
        return mapDimensions;
    }

    public GameManager getGameManager()
    {
        return gameManager;
    }
}
