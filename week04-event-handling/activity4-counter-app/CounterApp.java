import javax.swing.*;
import java.awt.*;

public class CounterApp extends JFrame {

    private int count = 0;
    private JLabel countLabel;

    public CounterApp() {
        setTitle("Counter Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        countLabel = new JLabel("Count: 0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JButton incrementButton = new JButton("Increment");
        JButton decrementButton = new JButton("Decrement");
        JButton resetButton = new JButton("Reset");

        incrementButton.addActionListener(e -> {
            count++;
            updateLabel();
        });

        decrementButton.addActionListener(e -> {
            if (count > 0) {
                count--;
            }
            updateLabel();
        });

        resetButton.addActionListener(e -> {
            count = 0;
            updateLabel();
        });

        add(countLabel);
        add(incrementButton);
        add(decrementButton);
        add(resetButton);

        setVisible(true);
    }

    private void updateLabel() {
        countLabel.setText("Count: " + count);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CounterApp());
    }
}