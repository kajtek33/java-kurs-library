package pl.kurs.library.service;

import pl.kurs.library.domain.Book;
import pl.kurs.library.dto.BookDto;
import pl.kurs.library.exception.BookNotFoundException;
import pl.kurs.library.repository.BookRepository;

import java.util.List;

public class BookServiceImpl implements BookService {

    private final BookRepository books;
    public BookServiceImpl(BookRepository books) {
        this.books = books;
    }

    private BookDto toDto(Book book) {
        return new BookDto(book.getId(), book.getIsbn(), book.getTitle(), book.getAuthor(), book.getYear(), book.getAvailableCopies());
    }

    @Override
    public BookDto addBook(BookDto bookDto) {
        Book book = new Book(bookDto.id(), bookDto.isbn(), bookDto.title(), bookDto.author(), bookDto.year(), bookDto.availableCopies());
        Book saved = books.save(book);
        return toDto(saved);
    }

    @Override
    public BookDto findByIsbn(String isbn) {
        Book book = books.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("BRAK KSIĄZKI O PODANYM ISBN: " + isbn));
        return toDto(book);
    }

    @Override
    public List<BookDto> findAvailable() {
        return books.findAll().stream()
                .filter(book -> book.getAvailableCopies() > 0)
                .map(this::toDto)
                .toList();
    }

    @Override
    public List<BookDto> search(String query) {
        String q = query.toLowerCase();
        return books.findAll().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(q) ||
                        (book.getAuthor() != null && book.getAuthor().toLowerCase().contains(q)))
                .map(this::toDto)
                .toList();
    }
}
