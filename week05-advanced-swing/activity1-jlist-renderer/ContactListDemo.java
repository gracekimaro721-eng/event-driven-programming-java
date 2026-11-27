
import javax.swing.*;
import java.awt.*;

public class ContactListDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Contact List");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 400);
            frame.setLocationRelativeTo(null);

            String[] contacts = {
                "Alice — Online",
                "Bob — Offline",
                "Charlie — Online",
                "Diana — Away",
                "Edward — Offline"
            };

            JList<String> contactList = new JList<>(contacts);
            contactList.setFont(new Font("Arial", Font.PLAIN, 14));

            contactList.setCellRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                    JLabel label = (JLabel)
                        super.getListCellRendererComponent(
                            list, value, index, isSelected, cellHasFocus);

                    String text = value.toString();

                    if (text.contains("Online")) {
                        label.setForeground(Color.GREEN.darker());
                    } else if (text.contains("Away")) {
                        label.setForeground(Color.ORANGE.darker());
                    } else {
                        label.setForeground(Color.GRAY);
                    }

                    label.setBorder(
                        BorderFactory.createEmptyBorder(8, 10, 8, 10));

                    return label;
                }
            });

            JTextArea info = new JTextArea(3, 30);
            info.setEditable(false);

            contactList.addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    info.setText("Selected: " +
                        contactList.getSelectedValue());
                }
            });

            frame.add(new JScrollPane(contactList), BorderLayout.CENTER);
            frame.add(new JScrollPane(info), BorderLayout.SOUTH);

            frame.setVisible(true);
        });
    }
}

