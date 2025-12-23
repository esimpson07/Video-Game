package game;

import javax.swing.*;
import java.awt.*;

public class GameWindow {
    public GameWindow(GamePanel panel) {
        JFrame frame = new JFrame("Java Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        panel.requestFocusInWindow();
    }
}
