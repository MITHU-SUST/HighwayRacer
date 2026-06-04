import java.awt.*;

public class PlayerCar {
    private int currentLane = 1;
    private int lanePositions[] = {80, 155, 230, 305};
    private double x;
    private int y = 600;
    private int width = 40;
    private int height = 60;
    private int speed = 3;
    private int maxSpeed = 8;
    private int minSpeed = 1;
    private double horizontalVelocity = 0;
    private double verticalVelocity = 0;
    private double speedVelocity = 0;
    private static final double MOVE_SPEED = 4.0;
    private static final double MAX_HORIZONTAL_SPEED = 6.0;
    private static final double MAX_VERTICAL_SPEED = 4.0;
    private static final double SPEED_INCREMENT = 1;

    public PlayerCar() {
        this.x = lanePositions[currentLane];
    }

    public void moveLeft() {
        horizontalVelocity = -MAX_HORIZONTAL_SPEED;
    }

    public void moveRight() {
        horizontalVelocity = MAX_HORIZONTAL_SPEED;
    }

    public void stopMovement() {
        horizontalVelocity = 0;
    }

    public void moveForward() {
        verticalVelocity = -MAX_VERTICAL_SPEED;
    }

    public void moveBackward() {
        verticalVelocity = MAX_VERTICAL_SPEED;
    }

    public void stopVerticalMovement() {
        verticalVelocity = 0;
    }

    public void speedUp() {
        speedVelocity = SPEED_INCREMENT;
    }

    public void speedDown() {
        speedVelocity = -SPEED_INCREMENT;
    }

    public void stopSpeedChange() {
        speedVelocity = 0;
    }

    public void update() {
        x += horizontalVelocity;
        
        y += verticalVelocity;
        
        speed += speedVelocity;
        if (speed > maxSpeed) speed = maxSpeed;
        if (speed < minSpeed) speed = minSpeed;
        
        if (x < 60) x = 60;
        if (x + width > 340) x = 340 - width;
        
        if (y < 0) y = 0;
        if (y + height > 700) y = 700 - height;
    }

    public void increaseSpeed() {
        if (speed < maxSpeed) {
            speed += 2;
        }
    }

    public void decreaseSpeed() {
        if (speed > minSpeed) {
            speed -= 2;
        }
    }

    public int getSpeed() {
        return speed;
    }

    public void resetSpeed() {
        this.speed = 3;
    }

    public Rectangle getCollisionBox() {
        int bufferX = 3;
        int bufferY = 5;
        return new Rectangle((int)x + bufferX, y + bufferY, width - (bufferX * 2), height - (bufferY * 2));
    }

    public void draw(Graphics2D g) {
        int intX = (int)x;
        
        g.setColor(Color.RED);
        g.fillRect(intX, y, width, height);

        g.setColor(new Color(173, 216, 230));
        g.fillRect(intX + 3, y + 3, width - 6, 12);

        g.setColor(Color.BLACK);
        g.fillOval(intX + 2, y + 8, 6, 6);
        g.fillOval(intX + width - 8, y + 8, 6, 6);
        g.fillOval(intX + 2, y + height - 14, 6, 6);
        g.fillOval(intX + width - 8, y + height - 14, 6, 6);
    }

    public void reset() {
        this.currentLane = 1;
        this.x = lanePositions[currentLane];
        this.y = 600;
        this.horizontalVelocity = 0;
        this.verticalVelocity = 0;
        this.speed = 3;
    }

    public int getX() {
        return (int)x;
    }

    public int getY() {
        return y;
    }

    public int getCurrentLane() {
        return currentLane;
    }
}
