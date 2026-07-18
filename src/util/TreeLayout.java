package util;

import model.Node;

import java.awt.*;
import java.util.Map;
import java.util.HashMap;

public class TreeLayout {
    private final int Y_OFFSET = 60;
    private Map<Node, Point> nodeLocations;

    public TreeLayout() {
        nodeLocations = new HashMap<>();
    }

    // Calculates and returns the exact (x, y) coordinates for every node
    public Map<Node, Point> calculateLocations(Node root, int panelWidth){
        nodeLocations.clear();
        if(root != null){
            int rootX = panelWidth / 2;
            int rootY = 50;
            int initialXOffset = panelWidth / 4;
            calculateLocations(root, rootX, rootY, initialXOffset);
        }
        return nodeLocations;
    }
    private void calculateLocations(Node node, int x, int y, int xOffset){
        if(node == null) return;

        // Store current node's position
        nodeLocations.put(node, new Point(x, y));

        // Offset decreases every level (Offset /= 2)
        int nextXOffset = Math.max(xOffset / 2, 20);

        // Recurse for children
        calculateLocations(node.left, x - xOffset, y + Y_OFFSET, nextXOffset);
        calculateLocations(node.right, x + xOffset, y + Y_OFFSET, nextXOffset);
    }
}
