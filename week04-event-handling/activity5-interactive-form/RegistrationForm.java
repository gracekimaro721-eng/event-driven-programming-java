import javax.swing.*;
import java.awt.*;

public class RegistrationForm extends JFrame {

    private JTextField nameField, emailField;
    private JPasswordField passwordField;
    private JComboBox<String> courseBox;

    public RegistrationForm() {
        setTitle("Student Registration Form");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 2, 10, 10));

        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();

        courseBox = new JComboBox<>(new String[]{
            "BBIT", "Computer Science", "Cybersecurity"
        });

        JButton submitButton = new JButton("Submit");
        JButton clearButton = new JButton("Clear");
        JButton exitButton = new JButton("Exit");

        add(new JLabel("Full Name:"));
        add(nameField);

        add(new JLabel("Email:"));
        add(emailField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(new JLabel("Course:"));
        add(courseBox);

        add(submitButton);
        add(clearButton);
        add(exitButton);

        submitButton.addActionListener(e -> registerStudent());

        clearButton.addActionListener(e -> {
            nameField.setText("");
            emailField.setText("");
            passwordField.setText("");
            courseBox.setSelectedIndex(0);
        });

        exitButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void registerStudent() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all fields.");
        } else if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid email address.");
        } else {
            JOptionPane.showMessageDialog(this,
                "Registration successful!\nWelcome " + name);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationForm());
    }
}