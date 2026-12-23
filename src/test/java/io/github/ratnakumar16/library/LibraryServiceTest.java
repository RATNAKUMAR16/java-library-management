package io.github.ratnakumar16.library;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
    @Test
    void handlesCheckoutOverdueAndFineCalculation() {
        LibraryService service = new LibraryService();
        service.addBook("B1", "Signals and Systems", "Oppenheim");
        LocalDate checkoutDate = LocalDate.of(2026, 12, 1);
        Book issued = service.checkout("B1", "U101", checkoutDate, 14);
        assertTrue(issued.isCheckedOut());
        assertEquals(1, service.listOverdue(LocalDate.of(2026, 12, 18)).size());
        long fineCents = service.returnBook("B1", LocalDate.of(2026, 12, 18));
        assertEquals(1500, fineCents);
        assertEquals(1, service.searchByTitle("signals").size());
    }

    @Test
    void preventsInvalidTransitions() {
        LibraryService service = new LibraryService();
        service.addBook("B2", "Digital Design", "Morris Mano");
        assertThrows(IllegalStateException.class, () -> service.returnBook("B2", LocalDate.now()));
        service.checkout("B2", "U102", LocalDate.now(), 7);
        assertThrows(IllegalStateException.class, () -> service.checkout("B2", "U103", LocalDate.now(), 7));
    }
}
