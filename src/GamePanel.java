import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class GamePanel extends JPanel {

    private static final int GAME_WIDTH = 400;
    private static final int GAME_HEIGHT = 700;

    private static final int STATE_PLAYING = 0;
    private static final int STATE_PAUSED = 1;
    private static final int STATE_GAME_OVER = 2;

    private PlayerCar playerCar;
    private ArrayList<EnemyCar> enemies;
    private InputHandler input;

    private HighScore highScore;
    private Random random;
    private MusicPlayer musicPlayer;

    private Timer timer;

    private int gameState = STATE_PLAYING;
    private int distance = 0;

    private int baseSpeed = 3;
    private int enemySpeed = 3;

    private int spawnCounter = 0;
    private static final int SPAWN_INTERVAL = 45;
    private static final int MIN_GAP = 180;

    private boolean spaceLock = false;
    private boolean enterLock = false;

    public GamePanel() {

        setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        playerCar = new PlayerCar();
        enemies = new ArrayList<>();
        input = new InputHandler();
        highScore = new HighScore();
        random = new Random();
        musicPlayer = new MusicPlayer();

        addKeyListener(input);

        musicPlayer.playMusic("assets/Fairytale.wav");

        timer = new Timer(20, e -> updateGame());
        timer.start();

        requestFocusInWindow();
    }

    private void updateGame() {

        if (input.isExitPressed()) {
            System.exit(0);
        }

        if (input.isEnterPressed() && !enterLock) {
            restartGame();
            enterLock = true;
        }
        if (!input.isEnterPressed()) enterLock = false;

        if (input.isSpacePressed() && !spaceLock) {

            if (gameState == STATE_PLAYING)
                gameState = STATE_PAUSED;
            else if (gameState == STATE_PAUSED)
                gameState = STATE_PLAYING;

            spaceLock = true;
        }
        if (!input.isSpacePressed()) spaceLock = false;

        if (gameState != STATE_PLAYING) {
            repaint();
            return;
        }

        handleInput();
        playerCar.update();

        distance++;

        enemySpeed = baseSpeed + (distance / 200);
        if (enemySpeed > 25) enemySpeed = 25;

        spawnCounter++;
        if (spawnCounter >= SPAWN_INTERVAL) {
            spawnEnemy();
            spawnCounter = 0;
        }

        for (int i = enemies.size() - 1; i >= 0; i--) {

            EnemyCar e = enemies.get(i);
            e.update();

            if (e.isOffScreen()) {
                enemies.remove(i);
                continue;
            }

            if (checkCollision(playerCar, e)) {
                gameState = STATE_GAME_OVER;
                highScore.updateHighScore(distance);
            }
        }

        repaint();
    }

    private void spawnEnemy() {

        int lane = random.nextInt(4);

        for (EnemyCar e : enemies) {
            if (e.getLane() == lane && e.getY() < 200) {
                return;
            }
        }

        enemies.add(new EnemyCar(lane, enemySpeed));
    }

    private void handleInput() {

        if (input.isLeftPressed()) playerCar.moveLeft();
        else if (input.isRightPressed()) playerCar.moveRight();
        else playerCar.stopMovement();

        if (input.isUpPressed()) playerCar.moveForward();
        else if (input.isDownPressed()) playerCar.moveBackward();
        else playerCar.stopVerticalMovement();
    }

    private boolean checkCollision(PlayerCar p, EnemyCar e) {
        return p.getCollisionBox().intersects(e.getCollisionBox());
    }

    private void restartGame() {

        playerCar = new PlayerCar();
        enemies.clear();

        distance = 0;
        enemySpeed = 3;
        spawnCounter = 0;

        gameState = STATE_PLAYING;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(new Color(34, 139, 34));
        g2.fillRect(0, 0, 60, GAME_HEIGHT);
        g2.fillRect(340, 0, 60, GAME_HEIGHT);

        g2.setColor(Color.GRAY);
        g2.fillRect(60, 0, 280, GAME_HEIGHT);

        g2.setColor(Color.WHITE);
        g2.drawLine(120, 0, 120, GAME_HEIGHT);
        g2.drawLine(200, 0, 200, GAME_HEIGHT);
        g2.drawLine(280, 0, 280, GAME_HEIGHT);

        for (EnemyCar e : enemies) {
            e.draw(g2);
        }

        playerCar.draw(g2);

        if (gameState == STATE_PLAYING) {

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            g2.drawString("Distance: " + distance, 10, 20);
            g2.drawString("Speed: " + enemySpeed, 10, 40);
            g2.drawString("High Score: " + highScore.getHighScore(), 10, 60);
        }

        if (gameState == STATE_PAUSED) {

            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

            drawText(g2, "PAUSED");
        }

        if (gameState == STATE_GAME_OVER) {

            g2.setColor(new Color(0, 0, 0, 180));
            g2.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.drawString("GAME OVER", 90, 200);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 20));

            g2.drawString("Score: " + distance, 130, 280);
            g2.drawString("High Score: " + highScore.getHighScore(), 110, 320);

            g2.setFont(new Font("Arial", Font.PLAIN, 16));
            g2.drawString("Press ENTER to Restart", 110, 380);
        }
    }

    private void drawText(Graphics2D g, String text) {
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString(text, 130, 350);
    }
}