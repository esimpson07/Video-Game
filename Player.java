package game;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Player {

    private int x, y;                  // Player position
    private int width, height;          // Player hitbox
    private float xSpeed = 0;          // Horizontal speed
    private float ySpeed = 0;           // Vertical velocity
    private float maxXSpeed = 5;       // Sideways movement velocity
    private float maxYSpeed = 15;       // Initial jump velocity
    private float gravity = 0.5f;       // Gravity acceleration
    private float terminalVelocity = 30; // Max falling speed
    private boolean onGround = false;    // Whether player is on ground

    public Player(int startX, int startY, int width, int height) {
        this.x = startX;
        this.y = startY;
        this.width = width;
        this.height = height;
    }

    public void update() {
        // ---------- Horizontal movement ----------
        int xInput = Input.isKeyPressed(KeyEvent.VK_D) ? 1 : (Input.isKeyPressed(KeyEvent.VK_A) ? -1 : 0);
        x += xInput * maxXSpeed;
        x = Math.max(0, Math.min(x, Game.WIDTH - width));

        // ---------- Jump initiation ----------
        if (Input.isKeyPressed(KeyEvent.VK_W) && onGround) {
            ySpeed = -maxYSpeed; // Upwards
            onGround = false;
        }

        // ---------- Gravity with exponential decay ----------
        float acceleration = gravity * (float)Math.exp(-Math.abs(ySpeed) / terminalVelocity);
        ySpeed += acceleration;

        // Clamp to terminal velocity
        if (ySpeed > terminalVelocity) ySpeed = terminalVelocity;

        // ---------- Update vertical position ----------
        y += ySpeed;

        // ---------- Ground collision ----------
        if (y >= Game.HEIGHT - height) {
            y = Game.HEIGHT - height;
            ySpeed = 0;
            onGround = true;
        }
    }

    public void render(Graphics2D g2d) {
        g2d.setColor(Color.RED);
        g2d.fillRect(x, y, width, height);
    }
}