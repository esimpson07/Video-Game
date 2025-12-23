package game;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private Player player;

    public GamePanel(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new Input());

        // Initialize player at center
        player = new Player(width / 2 - 16, height / 2 - 16, 32, 32);
    }

    public void update() {
        // Update game logic
        player.update();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // Draw player
        player.render(g2d);

        // Placeholder text
        g2d.setColor(Color.WHITE);
        g2d.drawString("Use WASD to move the red square", 20, 20);
    }
}
