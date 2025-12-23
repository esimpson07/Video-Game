package game;

import javax.swing.*;

public class Game implements Runnable {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private Thread gameThread;
    private boolean running = false;

    private GamePanel panel;

    private final int TARGET_FPS = 60;
    private final int TARGET_UPS = 60;
    private int currentFPS = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Game().start();
        });
    }

    public void start() {
        panel = new GamePanel(WIDTH, HEIGHT);
        new GameWindow(panel);

        running = true;
        gameThread = new Thread(this, "GameThread");
        gameThread.start();
    }

    @Override
    public void run() {
        final double nsPerUpdate = 1_000_000_000.0 / TARGET_UPS;
        final double nsPerFrame = 1_000_000_000.0 / TARGET_FPS;

        long lastTime = System.nanoTime();
        long lastFpsCheck = System.currentTimeMillis();

        double updateDelta = 0;
        double frameDelta = 0;

        int frames = 0;

        while (running) {
            long now = System.nanoTime();
            long elapsed = now - lastTime;
            lastTime = now;

            updateDelta += elapsed / nsPerUpdate;
            frameDelta += elapsed / nsPerFrame;

            while (updateDelta >= 1) {
                update();
                updateDelta--;
            }

            if (frameDelta >= 1) {
                panel.repaint();
                frameDelta = 0;
                frames++; // count frames
            }

            if (System.currentTimeMillis() - lastFpsCheck >= 1000) {
                currentFPS = frames;
                frames = 0;
                lastFpsCheck += 1000;
            }
        }
    }

    public int getCurrentFPS() {
        return currentFPS;
    }

    private void update() {
        panel.update();
    }
}
