
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class HussainGame extends JPanel implements ActionListener {

    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 600;
    static final int UNIT_SIZE = 25;
    static final int GAME_UNITS = (SCREEN_WIDTH * SCREEN_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    static final int INITIAL_DELAY = 100;

    final int x[] = new int[GAME_UNITS];
    final int y[] = new int[GAME_UNITS];
    int bodyParts = 6;
    int applesEaten;
    int appleX;
    int appleY;
    int level = 1;
    char direction = 'R';
    boolean running = false;
    boolean showLevelUp = false;
    int levelUpTimer = 0;

    javax.swing.Timer timer;
    Random random;

    // Particle system for apple explosion effect
    class Particle {
        int x, y, life;
        Color color;

        Particle(int x, int y, Color color) {
            this.x = x;
            this.y = y;
            this.color = color;
            this.life = 20;
        }
    }

    List<Particle> particles = new ArrayList<>();

    public HussainGame() {
        random = new Random();
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setFocusable(true);
        startGame();
    }

    public void startGame() {
        newApple();
        running = true;
        timer = new javax.swing.Timer(INITIAL_DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Green background
        g2d.setColor(new Color(0, 120, 0)); // deep green
        g2d.fillRect(0, 0, getWidth(), getHeight());

        draw(g);
    }

    public void draw(Graphics g) {
        if (running) {
            // Optional grid lines
            g.setColor(new Color(50, 80, 50));
            for (int i = 0; i < SCREEN_HEIGHT / UNIT_SIZE; i++) {
                g.drawLine(i * UNIT_SIZE, 0, i * UNIT_SIZE, SCREEN_HEIGHT);
                g.drawLine(0, i * UNIT_SIZE, SCREEN_WIDTH, i * UNIT_SIZE);
            }

            // Draw apple
            g.setColor(Color.RED);
            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

            // Draw particles
            for (Particle p : particles) {
                g.setColor(new Color(p.color.getRed(), p.color.getGreen(), p.color.getBlue(),
                        Math.max(0, p.life * 10)));
                g.fillOval(p.x, p.y, 6, 6);
            }

            // Pink Snake Body
            for (int i = 0; i < bodyParts; i++) {
                int alpha = Math.max(80, 255 - (i * 10));
                g.setColor(new Color(255, 105, 180, alpha)); // Hot pink color
                g.fillRoundRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE, 15, 15);
            }

            // Score + Level
            g.setColor(Color.WHITE);
            g.setFont(new Font("Ink Free", Font.BOLD, 25));
            g.drawString("Score: " + applesEaten, 10, 25);
            g.drawString("Level: " + level, 10, 55);

            // Level up message
            if (showLevelUp) {
                g.setColor(Color.YELLOW);
                g.setFont(new Font("Ink Free", Font.BOLD, 50));
                g.drawString("LEVEL UP!", SCREEN_WIDTH / 2 - 120, SCREEN_HEIGHT / 2);
            }

        } else {
            gameOver(g);
        }
    }

    public void newApple() {
        boolean onSnake;
        do {
            onSnake = false;
            appleX = random.nextInt(SCREEN_WIDTH / UNIT_SIZE) * UNIT_SIZE;
            appleY = random.nextInt(SCREEN_HEIGHT / UNIT_SIZE) * UNIT_SIZE;

            for (int i = 0; i < bodyParts; i++) {
                if (x[i] == appleX && y[i] == appleY) {
                    onSnake = true;
                    break;
                }
            }
        } while (onSnake);
    }

    private boolean isSafePosition(int xPos, int yPos) {
        if (xPos < 0 || xPos >= SCREEN_WIDTH || yPos < 0 || yPos >= SCREEN_HEIGHT)
            return false;
        for (int i = 0; i < bodyParts; i++) {
            if (x[i] == xPos && y[i] == yPos)
                return false;
        }
        return true;
    }

    // AI to move snake safely toward the apple
    private void updateDirectionAI() {
        int headX = x[0];
        int headY = y[0];

        double minDist = Double.MAX_VALUE;
        int[][] directions = {{0, -UNIT_SIZE}, {0, UNIT_SIZE}, {-UNIT_SIZE, 0}, {UNIT_SIZE, 0}};
        char[] dirs = {'U', 'D', 'L', 'R'};

        for (int i = 0; i < 4; i++) {
            int nx = headX + directions[i][0];
            int ny = headY + directions[i][1];
            if (!isSafePosition(nx, ny)) continue;

            double dist = Math.hypot(appleX - nx, appleY - ny);
            if (dist < minDist) {
                minDist = dist;
                direction = dirs[i];
            }
        }
    }

    public void move() {
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case 'U' -> y[0] -= UNIT_SIZE;
            case 'D' -> y[0] += UNIT_SIZE;
            case 'L' -> x[0] -= UNIT_SIZE;
            case 'R' -> x[0] += UNIT_SIZE;
        }
    }

    public void checkApple() {
        if (x[0] == appleX && y[0] == appleY) {
            bodyParts++;
            applesEaten++;
            spawnParticles(appleX, appleY);

            if (applesEaten % 5 == 0) {
                level++;
                showLevelUp = true;
                levelUpTimer = 30;
                int newDelay = Math.max(40, INITIAL_DELAY - level * 5);
                timer.setDelay(newDelay);
            }
            newApple();
        }
    }

    private void spawnParticles(int cx, int cy) {
        for (int i = 0; i < 20; i++) {
            particles.add(new Particle(cx + random.nextInt(UNIT_SIZE),
                    cy + random.nextInt(UNIT_SIZE),
                    new Color(255, random.nextInt(150), random.nextInt(150))));
        }
    }

    public void checkCollisions() {
        for (int i = bodyParts - 1; i > 0; i--) {
            if (x[0] == x[i] && y[0] == y[i]) {
                running = false;
                break;
            }
        }

        if (x[0] < 0 || x[0] >= SCREEN_WIDTH || y[0] < 0 || y[0] >= SCREEN_HEIGHT)
            running = false;

        if (!running) timer.stop();
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 75));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (SCREEN_WIDTH - metrics1.stringWidth("Game Over")) / 2, SCREEN_HEIGHT / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + applesEaten,
                (SCREEN_WIDTH - metrics2.stringWidth("Score: " + applesEaten)) / 2,
                SCREEN_HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateDirectionAI();
            move();
            checkApple();
            checkCollisions();
        }

        particles.removeIf(p -> p.life-- <= 0);

        if (showLevelUp) {
            levelUpTimer--;
            if (levelUpTimer <= 0) showLevelUp = false;
        }

        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Hussain Snake Game - Pink Snake on Green Land");
        HussainGame gamePanel = new HussainGame();
        frame.add(gamePanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
