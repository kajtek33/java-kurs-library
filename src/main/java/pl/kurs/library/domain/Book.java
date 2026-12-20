package pl.kurs.library.domain;

import pl.kurs.library.exception.BookNotAvailableException;

public class Book {
    private Long id;
    private String isbn;
    private String title;
    private String author;
    private int year;
    private int availableCopies;

    public Book(Long id, String isbn, String title, String author, int year, int availableCopies) {
        this.id = id;

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN NIE MOŻE BYĆ PUSTY");
        }
        this.isbn = isbn;

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("TYTUŁ NIE MOŻE BYĆ PUSTY");
        }
        this.title = title;
        this.author = author;
        this.year = year;

        if (availableCopies < 0) {
            throw new IllegalArgumentException("NIEPRAWIDŁOWA WARTOŚĆ EGZEMPLARZY");
        }
        this.availableCopies = availableCopies;
    }

    public void borrow() {
        if (availableCopies == 0) {
            throw new BookNotAvailableException("TYTUŁ: " + title);
        }
        availableCopies--;
    }

    public void returnBack() {
        availableCopies++;
    }

    public Long getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }
}