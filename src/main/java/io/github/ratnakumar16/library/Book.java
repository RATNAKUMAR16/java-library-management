package io.github.ratnakumar16.library;

import java.time.LocalDate;

public record Book(String id, String title, String author, String borrowerId, LocalDate dueDate) {
    public Book {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Book ID is required");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title is required");
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author is required");
        id = id.trim(); title = title.trim(); author = author.trim();
    }

    public boolean isCheckedOut() { return borrowerId != null; }
}
