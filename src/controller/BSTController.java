package controller;

import model.BST;
import model.Node;

import java.util.Stack;
import java.util.List;

public class BSTController {
    private BST tree;
    private Stack<Node> undoStack;
    private Stack<Node> redoStack;

    public BSTController(){
        tree = new BST();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public BST getTree(){
        return tree;
    }

    // --- STATE MANAGEMENT ---
    private void saveState(){
        undoStack.push(tree.cloneTree());
        redoStack.clear();
    }

    public boolean undo(){
        if(!undoStack.isEmpty()){
            redoStack.push(tree.cloneTree());
            tree.restoreTree(undoStack.pop());
            return true;
        }
        return false;
    }

    public boolean redo(){
        if(!redoStack.isEmpty()){
            undoStack.push(tree.cloneTree());
            tree.restoreTree(redoStack.pop());
            return true;
        }
        return false;
    }

    public boolean canUndo(){
        return !undoStack.isEmpty();
    }
    public boolean canRedo(){
        return !redoStack.isEmpty();
    }

    // --- TREE OPERATIONS ---
    public void insert(int value){
        saveState();
        tree.insert(value);
    }

    public void delete(int value){
        saveState();
        tree.delete(value);
    }

    public List<Node> getSearchPath(int value){
        return tree.getSearchPath(value);
    }

    public boolean search(int value){
        return tree.search(value);
    }

    public void generateRandomTree(){
        saveState();
        tree = new BST();
        int nodeCount = (int) (Math.random() * 10) + 5;
        for(int i=0; i<nodeCount; i++){
            tree.insert((int) (Math.random() * 99) + 1);
        }
    }

    public void toggleAVL(boolean enable){
        saveState();
        if(enable) tree.convertToAVL();
        else tree.isAVLMode = false;
    }

    // --- DELEGATION METHODS ---
    public int getHeight(){ return tree.height(); }
    public String getInorder(){ return tree.getInorder(); }
    public String getPreorder(){ return tree.getPreorder(); }
    public String getPostorder(){ return tree.getPostorder(); }
    public String getLevelorder(){ return tree.getLevelorder(); }

    public String getStatisticsMessage(){
        if(tree.root == null) return "The tree is currently empty.";

        int totalNodes = tree.getTotalNodes();
        int leaves = tree.getLeafCount();
        int internalNodes = totalNodes - leaves;

        return "--- Tree Statistics ---\n\n" +
                "Total Nodes : " + totalNodes + "\n" +
                "Leaf Nodes : " + leaves + "\n" +
                "Internal Nodes : " + internalNodes + "\n" +
                "Tree Height : " +  tree.height() + "\n" +
                "Tree Diameter : " +  tree.getDiameter() + "\n" +
                "Is Balanced? : " +  (tree.isBalanced() ? "Yes" : "No");
    }
}