import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame("Life of Pi");
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Life of Pi - Game Setup Complete!", SwingConstants.CENTER);
        window.add(label);

        window.setVisible(true);
    }
}
