package com.library;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LibraryTest {

    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();

        library.addBook(
            new Book(1, "Java Basics", "James")
        );
    }

    @Test
    void shouldFindBookById() {

        Book book = library.findBookById(1);

        assertNotNull(book);
        assertEquals("Java Basics", book.getTitle());
    }

    @Test
    void shouldIssueAvailableBook() {

        boolean result = library.issueBook(1);

        assertTrue(result);
        assertFalse(
            library.findBookById(1).isAvailable()
        );
    }

    @Test
    void shouldReturnIssuedBook() {

        library.issueBook(1);

        boolean result = library.returnBook(1);

        assertTrue(result);
        assertTrue(
            library.findBookById(1).isAvailable()
        );
    }
}