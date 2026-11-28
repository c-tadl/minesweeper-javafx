package com.minesweeper;

import java.util.Random;
import javafx.scene.image.Image;
import javafx.scene.layout.*;

public class TextureManager {
    private static final int numForestTextures = 4; // Changes depending on textureCount
    private static final int numWaterTextures = 1; // Changes depending on textureCount
    public static final Background dirt_tex = createBackground("textures/dirt.png", 64, 64);

    //Making the flag image -George
    public static Background createBackgroundFlag(Background background) {
        Image img = new Image(
            Cell.class.getResourceAsStream("textures/flag.png"),
            64,64,
            true,
            false);
        BackgroundSize bgSize = new BackgroundSize(100, 100, true, true, true, false);
        BackgroundImage flagImg = new BackgroundImage( 
            img,
            BackgroundRepeat.NO_REPEAT,
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.CENTER,
            bgSize
        );
        BackgroundImage baseImg = background.getImages().get(0);
        return new Background(baseImg, flagImg);
    }     

    //Making the tile background -George
    public static Background createBackground(String path, int scaleFactorX, int scaleFactorY) {
        Image img = new Image(
            Cell.class.getResourceAsStream(path),
            scaleFactorX, scaleFactorY,
            true,
            false);
        BackgroundSize bgSize = new BackgroundSize(100, 100, true, true, true, false);
        BackgroundImage bgImg = new BackgroundImage( 
            img,
            BackgroundRepeat.NO_REPEAT,
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.CENTER,
            bgSize
        );
        return new Background(bgImg);
    }

    public static Background getRandomForestTex()
    {
        Random random = new Random();
        int randCat = random.nextInt(10) + 1; // if 1-3 -> forest, if 4 -> water
        
        Background background;
        if (randCat <= 9)
        {
            int randVal = random.nextInt(numForestTextures) + 1;
            background = createBackground("textures/forest_" + randVal + ".png", 64, 64);
        }
        else if (randCat <= 10)
        {
            int randVal = random.nextInt(numWaterTextures) + 1;
            background = createBackground("textures/water_" + randVal + ".png", 64, 64);
        }
        else
        {
            background = createBackground("textures/tile_1" + ".png", 64, 64); // Default
        }
        return background;
    }
}
