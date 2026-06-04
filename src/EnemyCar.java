import java.awt.*;

public class EnemyCar {
    private int lane;
    private int lanePositions[] = {80, 155, 230, 305};
    private int x;
    private int y;
    private int width = 40;
    private int height = 60;
    private int speed;

    public EnemyCar(int lane, int speed) {
        this.lane = lane;
        this.x = lanePositions[lane];
        this.y = -60;
        this.speed = speed;
    }

    public void update() {
        y += speed;
    }

    public boolean isOffScreen() {
        return y > 700;
    }

    public Rectangle getCollisionBox() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(0, 100, 255));
        g.fillRect(x, y, width, height);

        g.setColor(new Color(255, 255, 150));
        g.fillRect(x + 5, y + 5, width - 10, 15);

        g.setColor(Color.BLACK);
        g.fillOval(x + 3, y + 10, 8, 8);
        g.fillOval(x + width - 11, y + 10, 8, 8);
        g.fillOval(x + 3, y + height - 18, 8, 8);
        g.fillOval(x + width - 11, y + height - 18, 8, 8);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getLane() {
        return lane;
    }

    public int getSpeed() {
        return speed;
    }
}
