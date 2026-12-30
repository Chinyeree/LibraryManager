
package com.mylibrary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class BookTest {

    @Test
    void testBookCreation() {
        Book book = new Book(1, "Java Programming", "John Smith", true);

        assertEquals(1, book.getBookId());
        assertEquals("Java Programming", book.getTitle());
        assertEquals("John Smith", book.getAuthor());
        assertTrue(book.isAvailable());
    }

    @Test
    void testUpdateBookProperties() {
        Book book = new Book(1, "Java Programming", "John Smith", true);

        book.setBookId(2);
        book.setTitle("Advanced Java");
        book.setAuthor("Jane Smith");
        book.setAvailable(false);

        assertEquals(2, book.getBookId());
        assertEquals("Advanced Java", book.getTitle());
        assertEquals("Jane Smith", book.getAuthor());
        assertFalse(book.isAvailable());
    }

    @Test
    void testJavaFXProperties() {
        Book book = new Book(1, "Java Programming", "John Smith", true);

        assertEquals(1, book.bookIdProperty().get());
        assertEquals("Java Programming", book.titleProperty().get());
        assertEquals("John Smith", book.authorProperty().get());
        assertTrue(book.availableProperty().get());
    }
}
