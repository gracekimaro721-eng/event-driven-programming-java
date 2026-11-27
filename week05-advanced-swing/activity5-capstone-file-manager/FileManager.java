
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.*;
import java.awt.*;

public class FileManager extends JFrame {

    private JTree folderTree;
    private JTable fileTable;
    private DefaultTableModel tableModel;
    private JLabel statusBar;

    public FileManager() {
        setTitle("Java File Manager - Demo");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createToolbar();
        createMainPanel();
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem refresh = new JMenuItem("Refresh");
        JMenuItem exit = new JMenuItem("Exit");
        JMenuItem about = new JMenuItem("About");

        refresh.addActionListener(e -> showSampleFiles());
        exit.addActionListener(e -> System.exit(0));

        about.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Java File Manager\nDemo version using sample data."));

        fileMenu.add(refresh);
        fileMenu.add(exit);
        helpMenu.add(about);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createToolbar() {
        JToolBar toolbar = new JToolBar();

        JButton home = new JButton("Home");
        JButton refresh = new JButton("Refresh");

        home.addActionListener(e -> showSampleFiles());
        refresh.addActionListener(e -> showSampleFiles());

        toolbar.add(home);
        toolbar.add(refresh);

        add(toolbar, BorderLayout.NORTH);
    }

    private void createMainPanel() {
        DefaultMutableTreeNode root =
            new DefaultMutableTreeNode("My Computer");

        DefaultMutableTreeNode documents =
            new DefaultMutableTreeNode("Documents");
        DefaultMutableTreeNode pictures =
            new DefaultMutableTreeNode("Pictures");
        DefaultMutableTreeNode projects =
            new DefaultMutableTreeNode("Projects");

        root.add(documents);
        root.add(pictures);
        root.add(projects);

        folderTree = new JTree(root);

        folderTree.addTreeSelectionListener(e -> {
            Object selected = folderTree.getLastSelectedPathComponent();

            if (selected != null) {
                showFolder(selected.toString());
            }
        });

        tableModel = new DefaultTableModel(
            new String[]{"Name", "Type", "Size"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        fileTable = new JTable(tableModel);

        JSplitPane splitPane = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT,
            new JScrollPane(folderTree),
            new JScrollPane(fileTable));

        splitPane.setDividerLocation(230);

        add(splitPane, BorderLayout.CENTER);

        statusBar = new JLabel("Ready - Demo Mode");
        add(statusBar, BorderLayout.SOUTH);

        showSampleFiles();
    }

    private void showSampleFiles() {
        showFolder("My Computer");
    }

    private void showFolder(String folder) {
        tableModel.setRowCount(0);

        if (folder.equals("Documents")) {
            tableModel.addRow(new Object[]{"Notes.txt", "Text File", "2 KB"});
            tableModel.addRow(new Object[]{"Assignment.docx", "Document", "45 KB"});
        } else if (folder.equals("Pictures")) {
            tableModel.addRow(new Object[]{"Photo.jpg", "Image", "120 KB"});
            tableModel.addRow(new Object[]{"Logo.png", "Image", "80 KB"});
        } else if (folder.equals("Projects")) {
            tableModel.addRow(new Object[]{"Calculator.java", "Java File", "5 KB"});
            tableModel.addRow(new Object[]{"StudentSystem.java", "Java File", "8 KB"});
        } else {
            tableModel.addRow(new Object[]{"Documents", "Folder", "-"});
            tableModel.addRow(new Object[]{"Pictures", "Folder", "-"});
            tableModel.addRow(new Object[]{"Projects", "Folder", "-"});
        }

        statusBar.setText("Current folder: " + folder + " (Demo Mode)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new FileManager().setVisible(true));
    }
}
