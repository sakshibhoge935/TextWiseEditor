import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class TextWiseEditor extends JFrame {

    private JTextArea textArea;
    private JFileChooser fileChooser;
    private JLabel statusBar;
    private boolean isDarkMode = false;

    public TextWiseEditor() {
        setTitle("Text Wise: A Smart Text Editor");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Initialize the text area
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Create menu bar
        createMenuBar();

        // Initialize the file chooser
        fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt"));

        // Status bar setup
        statusBar = new JLabel("Words: 0 | Characters: 0 | Read Time: 0 min");
        add(statusBar, BorderLayout.SOUTH);

        // Update status bar on text change
        textArea.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                updateStatusBar();
            }
        });

        setLocationRelativeTo(null); // Center the window on screen
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // File menu
        JMenu fileMenu = new JMenu("File");
        menuBar.add(fileMenu);

        // Open menu item
        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> openFile());
        fileMenu.add(openItem);

        // Save menu item
        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> saveFile());
        fileMenu.add(saveItem);

        // Exit menu item
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        // View menu for theme toggle
        JMenu viewMenu = new JMenu("View");
        menuBar.add(viewMenu);

        // Toggle dark/light mode menu item
        JMenuItem themeToggle = new JMenuItem("Toggle Dark/Light Mode");
        themeToggle.addActionListener(e -> toggleTheme());
        viewMenu.add(themeToggle);
    }

    private void openFile() {
        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
                textArea.setText("");
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                updateStatusBar();
            } catch (IOException e) {
                showError("Error opening file: " + e.getMessage());
            }
        }
    }

    private void saveFile() {
        int returnValue = fileChooser.showSaveDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(selectedFile))) {
                writer.write(textArea.getText());
            } catch (IOException e) {
                showError("Error saving file: " + e.getMessage());
            }
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void updateStatusBar() {
        String text = textArea.getText();
        int wordCount = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;
        int charCount = text.length();
        int readTime = Math.max(1, wordCount / 200); // Assuming 200 WPM

        statusBar.setText("Words: " + wordCount + " | Characters: " + charCount + " | Read Time: " + readTime + " min");
    }

    private void toggleTheme() {
        if (isDarkMode) {
            textArea.setBackground(Color.WHITE);
            textArea.setForeground(Color.BLACK);
            statusBar.setForeground(Color.BLACK);
            isDarkMode = false;
        } else {
            textArea.setBackground(Color.DARK_GRAY);
            textArea.setForeground(Color.WHITE);
            statusBar.setForeground(Color.WHITE);
            isDarkMode = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TextWiseEditor editor = new TextWiseEditor();
            editor.setVisible(true);
        });
    }
}

