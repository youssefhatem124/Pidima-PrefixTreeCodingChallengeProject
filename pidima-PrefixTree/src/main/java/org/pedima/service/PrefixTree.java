package org.pedima.service;

import org.pedima.model.PrefixTreeNode;

public class PrefixTree {
    private PrefixTreeNode root;

    public PrefixTree() {
        root = new PrefixTreeNode();
    }

    public void insert(String key, String value) {
        PrefixTreeNode current = root;
        for (char ch : key.toLowerCase().toCharArray()) {
            int index = ch - 'a';
            if (current.getChildren()[index] == null) {
                current.getChildren()[index] = new PrefixTreeNode();
            }
            current = current.getChildren()[index];
        }
        current.setEndOfWord(true);
        current.setValue(value);
    }

    public String lookup(String key) {
        PrefixTreeNode node = findNode(key);
        return node != null && node.isEndOfWord() ? node.getValue() : null;
    }

    public boolean update(String key, String newValue) {
        PrefixTreeNode node = findNode(key);
        if (node != null && node.isEndOfWord()) {
            node.setValue(newValue);
            return true;
        }
        return false;
    }

    public boolean delete(String key) {
        if (key == null) return false;
        return deleteHelper(root, key.toLowerCase(), 0);
    }

    private boolean deleteHelper(PrefixTreeNode current, String key, int index) {
        if (current == null) {
            return false;
        }

        if (index == key.length()) {
            if (!current.isEndOfWord()) {
                return false;
            }
            current.setEndOfWord(false);
            current.setValue(null);
            return true;
        }

        int childIndex = key.charAt(index) - 'a';
        if (childIndex < 0 || childIndex >= current.getChildren().length) {
            return false;
        }

        PrefixTreeNode child = current.getChildren()[childIndex];
        if (child == null) {
            return false;
        }

        boolean deleted = deleteHelper(child, key, index + 1);
        if (deleted && !child.isEndOfWord() && isEmpty(child.getChildren())) {
            current.getChildren()[childIndex] = null;
        }
        return deleted;
    }

    private boolean isEmpty(PrefixTreeNode[] children) {
        for (PrefixTreeNode child : children) {
            if (child != null) {
                return false;
            }
        }
        return true;
    }
    private PrefixTreeNode findNode(String key) {
        PrefixTreeNode current = root;
        for (char ch : key.toLowerCase().toCharArray()) {
            int index = ch - 'a';
            current = current.getChildren()[index];
            if (current == null) {
                return null;
            }
        }
        return current;
    }

}