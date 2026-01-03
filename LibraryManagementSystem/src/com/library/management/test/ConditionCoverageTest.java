package com.library.management.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.library.management.BookManager;

public class ConditionCoverageTest {
    BookManager manager = new BookManager();

    @Test
    public void testFinePositiveCondition() {
        assertEquals(30, manager.calculateFine(3)); // True
    }

    @Test
    public void testFineNegativeCondition() {
        assertEquals(0, manager.calculateFine(0)); // False
    }
}
