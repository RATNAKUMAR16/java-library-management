import java.util.LinkedHashMap;
import java.util.Map;

public final class Catalog {
    public record Book(String id, String title, boolean checkedOut) { }
    private final Map<String, Book> books = new LinkedHashMap<>();
    public void add(String id, String title) {
        if (id == null || id.isBlank() || title == null || title.isBlank()) throw new IllegalArgumentException("ID and title required");
        if (books.putIfAbsent(id, new Book(id, title, false)) != null) throw new IllegalArgumentException("duplicate book ID");
    }
    public Book setCheckedOut(String id, boolean checkedOut) {
        Book current = books.get(id);
        if (current == null || current.checkedOut() == checkedOut) throw new IllegalArgumentException("unknown book or invalid state transition");
        Book updated = new Book(current.id(), current.title(), checkedOut); books.put(id, updated); return updated;
    }
    public int size() { return books.size(); }
}
