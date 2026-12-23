package io.github.ratnakumar16.library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public final class LibraryService {
    private static final long FINE_PER_DAY_CENTS = 500;
    private final Map<String, Book> catalog = new LinkedHashMap<>();

    public void addBook(String id, String title, String author) {
        Book book = new Book(id, title, author, null, null);
        if (catalog.putIfAbsent(book.id(), book) != null) {
            throw new IllegalArgumentException("Duplicate book ID: " + book.id());
        }
    }

    public Book checkout(String bookId, String borrowerId, LocalDate today, int loanDays) {
        Book book = requireBook(bookId);
        if (book.isCheckedOut()) throw new IllegalStateException("Book is already checked out");
        if (borrowerId == null || borrowerId.isBlank()) throw new IllegalArgumentException("Borrower ID is required");
        if (loanDays <= 0) throw new IllegalArgumentException("Loan days must be positive");
        Book updated = new Book(book.id(), book.title(), book.author(), borrowerId.trim(), today.plusDays(loanDays));
        catalog.put(book.id(), updated);
        return updated;
    }

    public long returnBook(String bookId, LocalDate returnDate) {
        Book book = requireBook(bookId);
        if (!book.isCheckedOut()) throw new IllegalStateException("Book is not checked out");
        long overdueDays = Math.max(0, ChronoUnit.DAYS.between(book.dueDate(), returnDate));
        catalog.put(book.id(), new Book(book.id(), book.title(), book.author(), null, null));
        return overdueDays * FINE_PER_DAY_CENTS;
    }

    public List<Book> searchByTitle(String query) {
        if (query == null || query.isBlank()) return List.of();
        String needle = query.trim().toLowerCase(Locale.ROOT);
        return catalog.values().stream()
                .filter(b -> b.title().toLowerCase(Locale.ROOT).contains(needle))
                .toList();
    }

    public List<Book> listOverdue(LocalDate asOfDate) {
        return catalog.values().stream()
                .filter(b -> b.isCheckedOut() && b.dueDate().isBefore(asOfDate))
                .toList();
    }

    private Book requireBook(String bookId) {
        Book book = catalog.get(bookId);
        if (book == null) throw new NoSuchElementException("Unknown book ID: " + bookId);
        return book;
    }
}
