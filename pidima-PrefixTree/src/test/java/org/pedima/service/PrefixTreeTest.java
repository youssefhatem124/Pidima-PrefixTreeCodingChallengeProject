package org.pedima.service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PrefixTreeTest {
    private PrefixTree trie;

    @Before
    public void setUp() {
        trie = new PrefixTree();
    }

    @Test
    public void testInsertAndLookup() {
        // Test basic insert and lookup
        trie.insert("hello", "world");
        assertEquals("world", trie.lookup("hello"));
        assertEquals("world", trie.lookup("HELLO")); // Test case insensitivity

        // Test multiple insertions
        trie.insert("hell", "underworld");
        trie.insert("help", "assistance");
        assertEquals("world", trie.lookup("hello"));
        assertEquals("underworld", trie.lookup("hell"));
        assertEquals("assistance", trie.lookup("help"));

        // Test non-existent keys
        assertNull(trie.lookup("hel"));
        assertNull(trie.lookup("helicopter"));
        assertNull(trie.lookup(""));
    }

    @Test
    public void testUpdate() {
        // Test update on existing key
        trie.insert("test", "original");
        assertTrue(trie.update("test", "updated"));
        assertEquals("updated", trie.lookup("test"));

        // Test update with different case
        assertTrue(trie.update("TEST", "new value"));
        assertEquals("new value", trie.lookup("test"));

        // Test update on non-existent key
        assertFalse(trie.update("nonexistent", "value"));
        assertNull(trie.lookup("nonexistent"));
    }

    @Test
    public void testDelete() {
        // Test basic deletion
        trie.insert("test", "value");
        assertTrue(trie.delete("test"));
        assertNull(trie.lookup("test"));

        // Test case-insensitive deletion
        trie.insert("hello", "world");
        assertTrue(trie.delete("HELLO"));
        assertNull(trie.lookup("hello"));

        // Test deletion with shared prefixes
        trie.insert("test", "value1");
        trie.insert("testing", "value2");
        assertTrue(trie.delete("test"));
        assertNull(trie.lookup("test"));
        assertEquals("value2", trie.lookup("testing"));

        // Test deletion of non-existent keys
        assertFalse(trie.delete("nonexistent"));
        assertFalse(trie.delete(""));
    }

    @Test
    public void testEmptyTree() {
        // Test operations on empty tree
        assertNull(trie.lookup("test"));
        assertFalse(trie.update("test", "value"));
        assertFalse(trie.delete("test"));
    }

    @Test
    public void testSpecialCases() {
        // Test empty string
        trie.insert("", "empty");
        assertEquals("empty", trie.lookup(""));
        assertTrue(
                trie.delete(""));

        // Test single character
        trie.insert("a", "first");
        assertEquals("first", trie.lookup("a"));
        assertTrue(trie.update("a", "updated"));
        assertEquals("updated", trie.lookup("a"));
    }
}