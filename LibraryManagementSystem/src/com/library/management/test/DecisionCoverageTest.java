package com.library.management.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.library.management.BookManager;

public class DecisionCoverageTest {
    BookManager manager = new BookManager();

    @Test
    public void testIsBookAvailableTrue() {
        assertTrue(manager.isBookAvailable(4, 1));
    }

    @Test
    public void testIsBookAvailableFalse() {
        assertFalse(manager.isBookAvailable(2, 2));
    }
}
