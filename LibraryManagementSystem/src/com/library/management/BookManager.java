package com.library.management;

public class BookManager {
    public boolean isBookAvailable(int totalCopies, int issuedCopies) {
        return totalCopies > issuedCopies;
    }

    public String issueBook(int totalCopies, int issuedCopies) {
        if (isBookAvailable(totalCopies, issuedCopies)) {
            return "Book Issued";
        } else {
            return "Book Not Available";
        }
    }

    public int calculateFine(int overdueDays) {
        if (overdueDays <= 0) return 0;
        return overdueDays * 10;
    }
}
