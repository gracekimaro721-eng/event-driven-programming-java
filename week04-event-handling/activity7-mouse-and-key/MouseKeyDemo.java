
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseKeyDemo extends JFrame {

    private JLabel statusLabel;
    private int x = 150;
    private int y = 100;
    private JPanel drawingPanel;

    public MouseKeyDemo() {
        setTitle("Mouse and Keyboard Events");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        statusLabel = new JLabel("Click or move the box using arrow keys");
        add(statusLabel, BorderLayout.SOUTH);

        drawingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.BLUE);
                g.fillRect(x, y, 50, 50);
            }
        };

        drawingPanel.setBackground(Color.WHITE);

        drawingPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                statusLabel.setText(
                    "Mouse clicked at: " + e.getX() + ", " + e.getY()
                );
            }
        });

        add(drawingPanel, BorderLayout.CENTER);

        // Capture keyboard events using Swing Key Bindings
        InputMap inputMap = getRootPane().getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ActionMap actionMap = getRootPane().getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "up");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "down");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "left");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "right");

        actionMap.put("up", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                y -= 10;
                statusLabel.setText("Moving UP");
                drawingPanel.repaint();
            }
        });

        actionMap.put("down", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                y += 10;
                statusLabel.setText("Moving DOWN");
                drawingPanel.repaint();
            }
        });

        actionMap.put("left", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                x -= 10;
                statusLabel.setText("Moving LEFT");
                drawingPanel.repaint();
            }
        });

        actionMap.put("right", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                x += 10;
                statusLabel.setText("Moving RIGHT");
                drawingPanel.repaint();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MouseKeyDemo());
    }
}
