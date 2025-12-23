package game;

import java.awt.Color;

public class TileLibrary {
    public static final Tile STONE = new Tile(32, 32, new Color(100, 100, 100), true);
    public static final Tile DIRT  = new Tile(32, 32, new Color(150, 75, 0), true);
    public static final Tile GRASS = new Tile(32, 32, new Color(50, 150, 50), false);

    // Array for easy referencing by ID
    public static final Tile[] TILES = {STONE, DIRT, GRASS};
}