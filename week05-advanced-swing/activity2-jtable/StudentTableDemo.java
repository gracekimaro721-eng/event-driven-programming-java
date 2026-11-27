
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StudentTableDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Student Database");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(700, 500);
            frame.setLocationRelativeTo(null);

            String[] columns = {"ID", "Name", "Age", "Grade", "GPA"};

            Object[][] data = {
                {101, "Alice Johnson", 20, "A", 3.85},
                {102, "Bob Smith", 22, "B", 3.20},
                {103, "Charlie Brown", 19, "A-", 3.70},
                {104, "Diana Prince", 21, "B+", 3.40},
                {105, "Edward Norton", 23, "C", 2.50},
                {106, "Fiona Green", 20, "A", 3.95}
            };

            DefaultTableModel model = new DefaultTableModel(data, columns) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 1 || column == 3;
                }
            };

            JTable table = new JTable(model);
            table.setRowHeight(25);

            table.getColumnModel().getColumn(4).setCellRenderer(
                new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(
                        JTable table, Object value, boolean selected,
                        boolean focus, int row, int column) {

                        Component c = super.getTableCellRendererComponent(
                            table, value, selected, focus, row, column);

                        if (!selected && value instanceof Double) {
                            c.setForeground(
                                (Double) value < 3.0
                                ? Color.RED : Color.BLACK);
                        }

                        return c;
                    }
                }
            );

            JButton addButton = new JButton("Add Student");
            JButton deleteButton = new JButton("Delete Selected");
            JButton clearButton = new JButton("Clear All");

            addButton.addActionListener(e -> {
                String name = JOptionPane.showInputDialog(frame,
                    "Enter student name:");
                if (name == null || name.trim().isEmpty()) return;

                String ageStr = JOptionPane.showInputDialog(frame,
                    "Enter age:");
                String grade = JOptionPane.showInputDialog(frame,
                    "Enter grade:");
                String gpaStr = JOptionPane.showInputDialog(frame,
                    "Enter GPA:");

                if (ageStr == null || grade == null || gpaStr == null) return;

                try {
                    int age = Integer.parseInt(ageStr);
                    double gpa = Double.parseDouble(gpaStr);
                    int id = 101 + model.getRowCount();

                    model.addRow(new Object[]{id, name, age, grade, gpa});
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Age and GPA must be numbers!");
                }
            });

            deleteButton.addActionListener(e -> {
                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(frame,
                        "Please select a student.");
                } else {
                    model.removeRow(row);
                }
            });

            clearButton.addActionListener(e -> {
                int choice = JOptionPane.showConfirmDialog(frame,
                    "Clear all students?", "Confirm",
                    JOptionPane.YES_NO_OPTION);

                if (choice == JOptionPane.YES_OPTION) {
                    model.setRowCount(0);
                }
            });

            JPanel buttons = new JPanel();
            buttons.add(addButton);
            buttons.add(deleteButton);
            buttons.add(clearButton);

            frame.add(new JScrollPane(table), BorderLayout.CENTER);
            frame.add(buttons, BorderLayout.SOUTH);

            frame.setVisible(true);
        });
    }
}

