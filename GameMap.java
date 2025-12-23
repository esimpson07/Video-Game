package game;

import java.awt.Graphics2D;

public class GameMap {
    private int[][] mapData;       // 2D array storing tile IDs
    private int tileWidth, tileHeight;

    public GameMap(int width, int height, int tileWidth, int tileHeight) {
        this.tileWidth = tileWidth;
        this.tileHeight = tileHeight;
        mapData = new int[height][width]; // [row][column]
    }

    // Set a tile at a specific position
    public void setTile(int row, int col, int tileId) {
        if (row >= 0 && row < mapData.length && col >= 0 && col < mapData[0].length) {
            mapData[row][col] = tileId;
        }
    }

    // Get the tile object at a specific position
    public Tile getTile(int row, int col) {
        int tileId = mapData[row][col];
        return TileLibrary.TILES[tileId];
    }

    // Render the map
    public void render(Graphics2D g2d) {
        for (int row = 0; row < mapData.length; row++) {
            for (int col = 0; col < mapData[row].length; col++) {
                Tile tile = getTile(row, col);
                int x = col * tileWidth;
                int y = row * tileHeight;
                tile.render(g2d, x, y);
            }
        }
    }

    // Optional: check if a tile is solid at a grid position
    public boolean isSolid(int row, int col) {
        return getTile(row, col).isSolid();
    }
}