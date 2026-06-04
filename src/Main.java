import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;


public class Main extends JFrame {
    private GamePanel gamePanel;

    public Main() {
        this.setTitle("Highway Racer");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        gamePanel = new GamePanel();

        this.add(gamePanel);
        this.pack();

        this.setLocationRelativeTo(null);

        this.setVisible(true);

        gamePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                gamePanel.requestFocus();
            }
        });

        gamePanel.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main();
        });
    }
}
