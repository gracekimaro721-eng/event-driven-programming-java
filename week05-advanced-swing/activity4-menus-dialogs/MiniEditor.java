
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.io.*;
import java.nio.file.*;

public class MiniEditor extends JFrame {

    private JTextArea textArea;
    private JLabel wordCount;
    private File currentFile;

    public MiniEditor() {
        setTitle("Mini Text Editor");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        wordCount = new JLabel("Words: 0");
        add(wordCount, BorderLayout.SOUTH);

        textArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateCount(); }
            public void removeUpdate(DocumentEvent e) { updateCount(); }
            public void changedUpdate(DocumentEvent e) { updateCount(); }
        });

        createMenus();
        createToolbar();
    }

    private void updateCount() {
        String text = textArea.getText().trim();
        int count = text.isEmpty() ? 0 : text.split("\\s+").length;
        wordCount.setText("Words: " + count);
    }

    private void createMenus() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");

        newItem.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
        });

        openItem.addActionListener(e -> openFile());
        saveItem.addActionListener(e -> saveFile());
        saveAsItem.addActionListener(e -> saveAs());
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");

        cutItem.addActionListener(e -> textArea.cut());
        copyItem.addActionListener(e -> textArea.copy());
        pasteItem.addActionListener(e -> textArea.paste());

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Mini Text Editor\nCreated using Java Swing.",
                "About", JOptionPane.INFORMATION_MESSAGE));

        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createToolbar() {
        JToolBar toolbar = new JToolBar();

        JButton newButton = new JButton("New");
        JButton openButton = new JButton("Open");
        JButton saveButton = new JButton("Save");

        newButton.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
        });

        openButton.addActionListener(e -> openFile());
        saveButton.addActionListener(e -> saveFile());

        toolbar.add(newButton);
        toolbar.add(openButton);
        toolbar.add(saveButton);

        add(toolbar, BorderLayout.NORTH);
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();

            try {
                textArea.setText(Files.readString(currentFile.toPath()));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Could not open file.");
            }
        }
    }

    private void saveFile() {
        if (currentFile == null) {
            saveAs();
            return;
        }

        try {
            Files.writeString(currentFile.toPath(), textArea.getText());
            JOptionPane.showMessageDialog(this, "File saved successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save file.");
        }
    }

    private void saveAs() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            saveFile();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniEditor().setVisible(true));
    }
}
