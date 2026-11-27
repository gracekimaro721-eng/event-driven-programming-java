import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class ListenerDemo extends JFrame {

    private JLabel resultLabel;
    private JTextField nameField;

    public ListenerDemo() {
        setTitle("ItemListener and DocumentListener");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        // ItemListener: Checkbox
        JCheckBox checkBox = new JCheckBox("I like Java");

        resultLabel = new JLabel("Select the checkbox");

        checkBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                resultLabel.setText("You like Java!");
            } else {
                resultLabel.setText("You unchecked Java");
            }
        });

        // DocumentListener: Text field
        nameField = new JTextField(20);
        JLabel typingLabel = new JLabel("Type your name:");

        nameField.getDocument().addDocumentListener(
            new DocumentListener() {

                public void insertUpdate(DocumentEvent e) {
                    updateText();
                }

                public void removeUpdate(DocumentEvent e) {
                    updateText();
                }

                public void changedUpdate(DocumentEvent e) {
                    updateText();
                }

                private void updateText() {
                    typingLabel.setText("You typed: " + nameField.getText());
                }
            }
        );

        add(checkBox);
        add(resultLabel);
        add(new JLabel("Enter your name:"));
        add(nameField);
        add(typingLabel);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ListenerDemo());
    }
}