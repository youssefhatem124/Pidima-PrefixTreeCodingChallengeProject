package org.pedima.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class PrefixTreeNode {
    private String value;
    private boolean isEndOfWord;
    private PrefixTreeNode[] children = new PrefixTreeNode[26]; // Initialize array for lowercase letters
}