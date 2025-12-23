package game;

import java.awt.Color;
import java.awt.Graphics2D;

public class Tile {
    private int width, height;
    private Color color;
    private boolean solid; // whether the player can walk through it

    public Tile(int width, int height, Color color, boolean solid) {
        this.width = width;
        this.height = height;
        this.color = color;
        this.solid = solid;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Color getColor() { return color; }
    public boolean isSolid() { return solid; }

    public void render(Graphics2D g2d, int x, int y) {
        g2d.setColor(color);
        g2d.fillRect(x, y, width, height);
    }
}