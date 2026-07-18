package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BST {
    public Node root;
    public boolean isAVLMode = false;

    public BST() { this.root = null; }
    public Node getRoot() { return root; }

    // --- AVL ROTATION HELPERS ---
    private int getNodeHeight(Node N){
        if(N == null) return 0;
        return N.height;
    }
    private int getBalanceFactor(Node N){
        if(N == null) return 0;
        return getNodeHeight(N.left) - getNodeHeight(N.right);
    }
    private Node rightRotate(Node y){
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        y.height = Math.max(getNodeHeight(y.left), getNodeHeight(y.right)) + 1;
        x.height = Math.max(getNodeHeight(x.left), getNodeHeight(x.right)) + 1;

        return x;
    }
    private Node leftRotate(Node x){
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        x.height = Math.max(getNodeHeight(x.left), getNodeHeight(x.right)) + 1;
        y.height = Math.max(getNodeHeight(y.left), getNodeHeight(y.right)) + 1;

        return y;
    }

    // --- INSERT ---
    public void insert(int value){
        root = insert(root, value);
    }
    private Node insert(Node node, int value){
        if(node == null) return new Node(value);

        if(value < node.value) node.left = insert(node.left, value);
        else if(value > node.value) node.right = insert(node.right, value);
        else return node;

        node.height = Math.max(getNodeHeight(node.left), getNodeHeight(node.right)) + 1;

        if(!isAVLMode) return node;

        int balance = getBalanceFactor(node);

        // Left Left Case
        if(balance > 1 && value < node.left.value) return rightRotate(node);
        // Right Right Case
        if(balance < -1 && value > node.right.value) return leftRotate(node);
        // Left Right Case
        if(balance > 1 && value > node.left.value){
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // Right Left Case
        if(balance < -1 && value < node.right.value){
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // --- DELETE ---
    public void delete(int value){
        root = delete(root, value);
    }
    private Node delete(Node root, int value){
        if(root == null) return root;

        if(value < root.value) root.left = delete(root.left, value);
        else if(value > root.value) root.right = delete(root.right, value);
        else{
            if(root.left == null) return root.right;
            else if(root.right == null) return root.left;

            root.value = minValue(root.right);
            root.right = delete(root.right, root.value);
        }

        if(root == null) return root;

        root.height = Math.max(getNodeHeight(root.left), getNodeHeight(root.right)) + 1;

        if(!isAVLMode) return root;

        int balance = getBalanceFactor(root);

        // Left Left Case
        if(balance > 1 && getBalanceFactor(root.left) >= 0) return rightRotate(root);
        // Left Right Case
        if(balance > 1 && getBalanceFactor(root.left) < 0){
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        // Right Right Case
        if(balance < -1 && getBalanceFactor(root.right) <= 0) return leftRotate(root);
        // Right Left Case
        if(balance < -1 && getBalanceFactor(root.right) > 0){
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }
    private int minValue(Node root){
        int min = root.value;
        while(root.left != null){
            min = root.left.value;
            root = root.left;
        }
        return min;
    }

    // --- SEARCH ---
    public boolean search(int value){
        return search(root, value);
    }
    private boolean search(Node node, int value){
        if(node == null) return false;
        if(node.value == value) return true;

        if(value < node.value) return search(node.left, value);
        return search(node.right, value);
    }
    public List<Node> getSearchPath(int value){
        List<Node> path = new ArrayList<>();
        Node curr = root;

        while(curr != null){
            path.add(curr);

            if(curr.value == value) break;
            else if(curr.value > value) curr = curr.left;
            else curr = curr.right;
        }

        return path;
    }

    // ---- Height
    public int height(){
        return height(root);
    }
    private int height(Node node){
        if(node == null) return -1;

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    // ------ Preorder
    public void preorder(){
        preorder(root);
        System.out.println();
    }
    private void preorder(Node node) {
        if (node == null) return;

        System.out.println(node.value + " ");
        preorder(node.left);
        preorder(node.right);
    }
    public String getPreorder(){
        StringBuilder sb = new StringBuilder();
        getPreorder(root, sb);
        return sb.toString().trim();
    }
    private void getPreorder(Node root, StringBuilder sb){
        if(root != null){
            sb.append(root.value).append(" ");
            getPreorder(root.left, sb);
            getPreorder(root.right, sb);
        }
    }

    // ---------- Inorder
    public void inorder(){
        inorder(root);
        System.out.println();
    }
    private void inorder(Node node){
        if(node == null) return;

        inorder(node.left);
        System.out.print(node.value + " ");
        inorder(node.right);
    }
    public String getInorder(){
        StringBuilder sb = new StringBuilder();
        getInorder(root, sb);
        return sb.toString().trim();
    }
    private void getInorder(Node root, StringBuilder sb){
        if(root != null){
            getInorder(root.left, sb);
            sb.append(root.value).append(" ");
            getInorder(root.right, sb);
        }
    }

    // ------- Postorder
    public void postorder(){
        postorder(root);
        System.out.println();
    }
    private void postorder(Node node){
        if(node == null) return;

        postorder(node.left);
        postorder(node.right);
        System.out.println(node.value + " ");
    }
    public String getPostorder(){
        StringBuilder sb = new StringBuilder();
        getPostorder(root, sb);
        return sb.toString().trim();
    }
    private void getPostorder(Node root, StringBuilder sb){
        if(root != null){
            getPostorder(root.left, sb);
            getPostorder(root.right, sb);
            sb.append(root.value).append(" ");
        }
    }

    // ----- Levelorder
    public void levelorder(){
        if(root == null) return;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            Node curr = q.poll();
            System.out.print(curr.value + " ");

            if(curr.left != null) q.add(curr.left);
            if(curr.right != null) q.add(curr.right);
        }

        System.out.println();
    }

    public String getLevelorder(){
        if(root == null) return "";

        StringBuilder sb = new StringBuilder();
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            Node curr = q.poll();
            sb.append(curr.value).append(" ");

            if(curr.left != null) q.add(curr.left);
            if(curr.right != null) q.add(curr.right);
        }

        return sb.toString().trim();
    }

    // --- STATISTICS METHODS ---
    public int getTotalNodes(){
        return countNodes(root);
    }
    private int countNodes(Node node){
        if(node == null) return 0;
        return countNodes(node.left) + countNodes(node.right) + 1;
    }


    public int getLeafCount(){
        return countLeaves(root);
    }
    private int countLeaves(Node node){
        if(node == null) return 0;
        if(node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }


    public int getDiameter(){
        return calculateDiameter(root).diameter;
    }
    private class DiameterInfo{
        int height, diameter;
        DiameterInfo(int height, int diameter){
            this.height = height;
            this.diameter = diameter;
        }
    }
    private DiameterInfo calculateDiameter(Node node){
        if(node == null) return new DiameterInfo(0, 0);

        DiameterInfo leftInfo = calculateDiameter(node.left);
        DiameterInfo rightInfo = calculateDiameter(node.right);

        int height = Math.max(leftInfo.height, rightInfo.height) + 1;
        int diameter = Math.max(leftInfo.height + rightInfo.height + 1,
                                    Math.max(leftInfo.diameter, rightInfo.diameter));

        return new DiameterInfo(height, diameter);
    }

    public boolean isBalanced(){
        return checkBalanced(root) != -1;
    }
    private int checkBalanced(Node node){
        if(node == null) return 0;

        int leftHeight = checkBalanced(node.left);
        if(leftHeight == -1) return -1;

        int rightHeight = checkBalanced(node.right);
        if(rightHeight == -1) return -1;

        if(Math.abs(leftHeight - rightHeight) > 1) return -1;

        return Math.max(leftHeight, rightHeight) + 1;
    }

    // --- STATE MANAGEMENT (UNDO / REDO) ---
    public void convertToAVL(){
        this.isAVLMode = true;
        List<Integer> values = new ArrayList<>();
        extractValues(root, values);
        this.root = null;

        for(int val : values) insert(val);
    }

    private void extractValues(Node node, List<Integer> values){
        if(node != null){
            extractValues(node.left, values);
            values.add(node.value);
            extractValues(node.right, values);
        }
    }

    /**
     * Creates a completely independent clone of the current tree structure.
     */
    public Node cloneTree(){
        return deepCopy(this.root);
    }

    private Node deepCopy(Node node){
        if(node == null) return null;

        Node newNode = new Node(node.value);
        newNode.height = node.height;
        newNode.left = deepCopy(node.left);
        newNode.right = deepCopy(node.right);

        return newNode;
    }

    /**
     * Overwrites the current tree with a previously saved root node.
     */
    public void restoreTree(Node savedRoot){
        this.root = deepCopy(savedRoot);
    }
}
