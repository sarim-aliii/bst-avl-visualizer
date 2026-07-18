package ui;

import model.BST;
import model.Node;
import util.TreeLayout;

import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class TreePanel extends JPanel{
    private BST tree;
    private Map<Node, Point> nodeLocations;

    // Layout constants
    private final int Y_OFFSET = 60;   // Vertical gap b/w levels
    private final int NODE_RADIUS = 20;

    // Animation State
    private List<Node> searchPath;
    private int currSearchIdx = -1;
    private boolean isTargetFound = false;
    private Timer searchTimer;

    // Theme State
    private boolean isDarkMode = false;

    public TreePanel(){
        nodeLocations = new HashMap<>();
    }

    public void setDarkMode(boolean isDark){
        this.isDarkMode = isDark;
        repaint();
    }

    // Call this whenever the tree changes to redraw it
    public void updateTree(BST tree){
        this.tree = tree;
        this.searchPath = null;

        if(searchTimer != null && searchTimer.isRunning()){
            searchTimer.stop();
        }

        repaint();
    }

    public void animateSearch(List<Node> path, boolean found){
        this.searchPath = path;
        this.isTargetFound = found;
        this.currSearchIdx = 0;

        if(searchTimer != null && searchTimer.isRunning()){
            searchTimer.stop();
        }

        searchTimer = new Timer(600, e -> {
           if(currSearchIdx < searchPath.size() - 1){
               currSearchIdx++;
               repaint();
           }
           else searchTimer.stop();
        });

        repaint();   // Paint the first node immediately
        searchTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Gradient background
        if(isDarkMode){
            GradientPaint gp = new GradientPaint(0, 0, new Color(43, 47, 52), 0, getHeight(), new Color(17, 19, 21));
            g2.setPaint(gp);
        }
        else{
            GradientPaint gp = new GradientPaint(0, 0, new Color(245, 247, 250), 0, getHeight(), new Color(195, 207, 226));
            g2.setPaint(gp);
        }
        g2.fillRect(0, 0, getWidth(), getHeight());

        if(tree == null || tree.root == null) return;

        nodeLocations.clear();

        // Calculate dynamic starting positions based on window size
        int rootX = getWidth() / 2;
        int rootY = 50;
        int initialXOffset = getWidth() / 4;

        // 1. Calculate all node coordinates first
        TreeLayout layout = new TreeLayout();
        nodeLocations = layout.calculateLocations(tree.root, getWidth());

        // 2. Draw connections (lines)
        g2.setColor(isDarkMode ? new Color(200, 200, 200) : Color.DARK_GRAY);
        drawEdges(g2, tree.root);

        // 3. Draw nodes (circles) over the lines
        drawNodes(g2, tree.root);
    }

    private void drawEdges(Graphics2D g2, Node node){
        if(node == null) return;

        Point currentLoc = nodeLocations.get(node);

        if(node.left != null){
            Point leftLoc = nodeLocations.get(node.left);
            g2.drawLine(currentLoc.x, currentLoc.y, leftLoc.x, leftLoc.y);
            drawEdges(g2, node.left);
        }

        if(node.right != null){
            Point rightLoc = nodeLocations.get(node.right);
            g2.drawLine(currentLoc.x, currentLoc.y, rightLoc.x, rightLoc.y);
            drawEdges(g2, node.right);
        }
    }

    private void drawNodes(Graphics2D g2, Node node){
        if(node == null) return;

        Point loc = nodeLocations.get(node);
        int diameter = NODE_RADIUS * 2;
        int drawX = loc.x - NODE_RADIUS;
        int drawY = loc.y - NODE_RADIUS;

        Color bgColor = new Color(173, 216, 230);

        if(searchPath != null && currSearchIdx >= 0){
            if(node == searchPath.get(currSearchIdx)){
                if(currSearchIdx == searchPath.size() - 1 && isTargetFound) bgColor = Color.GREEN;
                else bgColor = Color.ORANGE;
            }
            else if(searchPath.indexOf(node) < currSearchIdx && searchPath.contains(node)){
                bgColor = new Color(255, 228, 181);
            }
        }

        // Background
        g2.setColor(bgColor);
        g2.fillOval(drawX, drawY, diameter, diameter);

        // Border
        g2.setColor(Color.BLUE);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(drawX, drawY, diameter, diameter);

        // Text
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics fm = g2.getFontMetrics();
        String valueStr = String.valueOf(node.value);
        int textWidth = fm.stringWidth(valueStr);
        int textHeight = fm.getAscent();

        // Center text perfectly inside the circle
        g2.drawString(valueStr, loc.x - (textWidth / 2), loc.y + (textHeight / 2) - 2);

        // Recurse for children
        drawNodes(g2, node.left);
        drawNodes(g2, node.right);
    }

    public void exportToPNG(String filename){
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        this.paint(g2);
        g2.dispose();

        try{
            ImageIO.write(image, "png", new File(filename));
            JOptionPane.showMessageDialog(this, "Tree exported successfully as " + filename, "Export Success", JOptionPane.INFORMATION_MESSAGE);
        }
        catch(IOException e){
            JOptionPane.showMessageDialog(this, "Failed to save image.", "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}