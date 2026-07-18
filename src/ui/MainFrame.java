package ui;


import controller.BSTController;
import model.Node;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    // Top Controls
    private JTextField inputField;
    private JButton btnAdd, btnDelete, btnSearch, btnTheme;
    private JButton btnUndo, btnRedo;
    private JLabel lblHeight, lblValue;
    private JToggleButton btnAVL;

    // Bottom Controls & Output
    private JButton btnInorder, btnPreorder, btnPostorder, btnLevelOrder;
    private JButton btnRandom, btnExport, btnStats;
    private JTextArea outputArea;

    // Canvas
    private TreePanel treePanel;
    private JPanel topPanel, bottomPanel, buttonPanel;

    private boolean isDarkMode = false;

    private BSTController controller;

    public MainFrame() {
        setTitle("BST VISUALIZER");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        controller = new BSTController();
        int[] initialValues = {50, 30, 20, 40, 70, 60, 80};
        for (int val : initialValues) controller.insert(val);

        setupTopPanel();
        setupCenterPanel();
        setupBottomPanel();

        setupListeners();
        updateUIState();
        applyTheme();
    }

    private void setupTopPanel() {
        topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        lblValue = new JLabel("Value:");
        inputField = new JTextField(8);

        btnAdd = new JButton("Add");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");

        btnUndo = new JButton("↺ Undo");
        btnRedo = new JButton("↻ Redo");
        btnAVL = new JToggleButton("🌳 Standard BST");

        lblHeight = new JLabel("Height : 0");
        lblHeight.setFont(new Font("Arial", Font.BOLD, 14));

        btnTheme = new JButton("🌙 Dark Mode");

        topPanel.add(lblValue);
        topPanel.add(inputField);
        topPanel.add(btnAdd);
        topPanel.add(btnDelete);
        topPanel.add(btnSearch);
        topPanel.add(Box.createHorizontalStrut(10));
        topPanel.add(btnUndo);
        topPanel.add(btnRedo);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(lblHeight);
        topPanel.add(Box.createHorizontalStrut(2));
        topPanel.add(btnAVL);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(btnTheme);

        add(topPanel, BorderLayout.NORTH);
    }

    private void setupCenterPanel() {
        treePanel = new TreePanel();
        treePanel.updateTree(controller.getTree());
        add(treePanel, BorderLayout.CENTER);
    }

    private void setupBottomPanel() {
        bottomPanel = new JPanel(new BorderLayout());
        buttonPanel = new JPanel(new FlowLayout());

        btnInorder = new JButton("Inorder");
        btnPreorder = new JButton("Preorder");
        btnPostorder = new JButton("Postorder");
        btnLevelOrder = new JButton("Level Order");
        btnRandom = new JButton("Random Tree");
        btnExport = new JButton("Export PNG");
        btnStats = new JButton("Statistics");

        buttonPanel.add(btnInorder);
        buttonPanel.add(btnPreorder);
        buttonPanel.add(btnPostorder);
        buttonPanel.add(btnLevelOrder);
        buttonPanel.add(Box.createHorizontalStrut(30));
        buttonPanel.add(btnRandom);
        buttonPanel.add(btnExport);
        buttonPanel.add(btnStats);

        outputArea = new JTextArea(3, 50);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.BOLD, 16));
        outputArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outputArea.setText("Traversal Output: ");

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupListeners() {
        btnAdd.addActionListener(e -> {
            try {
                int val = Integer.parseInt(inputField.getText().trim());
                controller.insert(val);
                inputField.setText("");
                updateUIState();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid integer to add.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            try {
                int val = Integer.parseInt(inputField.getText().trim());
                controller.delete(val);
                inputField.setText("");
                updateUIState();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid integer to delete.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSearch.addActionListener(e -> {
            try {
                int val = Integer.parseInt(inputField.getText().trim());
                List<Node> path = controller.getSearchPath(val);

                if (path.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "The tree is empty.", "Search", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                boolean found = controller.search(val);
                treePanel.animateSearch(path, found);

                if (!found) {
                    outputArea.setText("Search: Node " + val + " not found in the tree.");
                } else {
                    outputArea.setText("Search: Node " + val + " found!");
                }

                inputField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid integer to search.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRandom.addActionListener(e -> {
            controller.generateRandomTree();
            updateUIState();
            outputArea.setText("Generated a new random tree.");
        });

        btnExport.addActionListener(e -> {
            treePanel.exportToPNG("BST_Snapshot.png");
        });

        btnStats.addActionListener(e -> {
            String statsMessage = controller.getStatisticsMessage();
            if(statsMessage.equals("The tree is currently empty.")) {
                JOptionPane.showMessageDialog(this, statsMessage, "Statistics", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, statsMessage, "BST Statistics", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnInorder.addActionListener(e -> outputArea.setText("Inorder Traversal: \n" + controller.getInorder()));
        btnPreorder.addActionListener(e -> outputArea.setText("Preorder Traversal: \n" + controller.getPreorder()));
        btnPostorder.addActionListener(e -> outputArea.setText("Postorder Traversal: \n" + controller.getPostorder()));
        btnLevelOrder.addActionListener(e -> outputArea.setText("Level Order Traversal: \n" + controller.getLevelorder()));

        btnTheme.addActionListener(e -> {
            isDarkMode = !isDarkMode;
            btnTheme.setText(isDarkMode ? "☀️ Light Mode" : "🌙 Dark Mode");
            applyTheme();
        });

        btnUndo.addActionListener(e -> {
            if (controller.undo()) {
                updateUIState();
            }
        });

        btnRedo.addActionListener(e -> {
            if (controller.redo()) {
                updateUIState();
            }
        });

        btnAVL.addActionListener(e -> {
            boolean isSelected = btnAVL.isSelected();
            controller.toggleAVL(isSelected);

            if (isSelected) {
                btnAVL.setText("🌲 AVL Mode: ON");
                btnAVL.setForeground(new Color(34, 139, 34));
                outputArea.setText("Switched to AVL Mode. Tree has been balanced.");
            } else {
                btnAVL.setText("🌳 Standard BST");
                btnAVL.setForeground(isDarkMode ? Color.WHITE : Color.BLACK);
                outputArea.setText("Switched to Standard BST Mode. New nodes won't auto-balance.");
            }

            updateUIState();
        });
    }

    private void updateUIState() {
        treePanel.updateTree(controller.getTree());
        lblHeight.setText("Height : " + controller.getHeight());

        btnUndo.setEnabled(controller.canUndo());
        btnRedo.setEnabled(controller.canRedo());
    }

    private void applyTheme() {
        Color panelBg = isDarkMode ? new Color(30, 33, 36) : new Color(238, 238, 238);
        Color fg = isDarkMode ? Color.WHITE : Color.BLACK;
        Color textBg = isDarkMode ? new Color(43, 47, 52) : Color.WHITE;

        topPanel.setBackground(panelBg);
        bottomPanel.setBackground(panelBg);
        buttonPanel.setBackground(panelBg);

        lblValue.setForeground(fg);
        lblHeight.setForeground(fg);

        outputArea.setBackground(textBg);
        outputArea.setForeground(fg);
        inputField.setBackground(textBg);
        inputField.setForeground(fg);
        inputField.setCaretColor(fg);

        treePanel.setDarkMode(isDarkMode);
    }
}