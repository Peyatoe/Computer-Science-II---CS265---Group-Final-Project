
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class GroupprojFX {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Login Page");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel pane = new JPanel(new GridLayout(4, 1, 10, 10));
            pane.add(new JLabel("Enter a Username:"));
            pane.add(new JTextField());
            pane.add(new JLabel("Enter a Password:"));
            pane.add(new JPasswordField());

            frame.add(pane, BorderLayout.CENTER);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
