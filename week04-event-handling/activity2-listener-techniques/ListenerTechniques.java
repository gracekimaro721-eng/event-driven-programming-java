import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ListenerTechniques extends JFrame {

    private JLabel resultLabel;

    public ListenerTechniques() {
        setTitle("ActionListener Techniques");
        setSize(500, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        resultLabel = new JLabel("Click a button");

        JButton namedButton = new JButton("Named Class");
        JButton anonymousButton = new JButton("Anonymous");
        JButton lambdaButton = new JButton("Lambda");

        // 1. Named class
        namedButton.addActionListener(new NamedButtonListener());

        // 2. Anonymous inner class
        anonymousButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultLabel.setText("Anonymous class clicked");
            }
        });

        // 3. Lambda expression
        lambdaButton.addActionListener(e ->
            resultLabel.setText("Lambda clicked")
        );

        add(namedButton);
        add(anonymousButton);
        add(lambdaButton);
        add(resultLabel);

        setVisible(true);
    }

    // Named listener class
    private class NamedButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            resultLabel.setText("Named class clicked");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ListenerTechniques());
    }
}
