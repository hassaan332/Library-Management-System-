package com.library.management.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.library.management.BookManager;

public class StatementCoverageTest {
    BookManager manager = new BookManager();

    @Test
    public void testIssueBookAvailable() {
        assertEquals("Book Issued", manager.issueBook(5, 2));
    }

    @Test
    public void testIssueBookNotAvailable() {
        assertEquals("Book Not Available", manager.issueBook(2, 2));
    }

    @Test
    public void testCalculateFine() {
        assertEquals(50, manager.calculateFine(5));
    }

    @Test
    public void testCalculateFineZero() {
        assertEquals(0, manager.calculateFine(0));
    }
}
