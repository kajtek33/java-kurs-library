package pl.kurs.library.controller;

import pl.kurs.library.dto.*;
import pl.kurs.library.service.BookService;
import pl.kurs.library.service.LoanService;
import pl.kurs.library.service.MemberService;

import java.util.List;

public class LibraryController {
    private final BookService books;
    private final MemberService members;
    private final LoanService loans;

    public LibraryController(BookService books, MemberService members, LoanService loans) {
        this.books = books;
        this.members = members;
        this.loans = loans;
    }

    public BookDto handleAddBook(BookDto dto) {
        return books.addBook(dto);
    }

    public BookDto handleFindByIsbn(String isbn) {
        return books.findByIsbn(isbn);
    }

    public List<BookDto> handleFindAvailable() {
        return books.findAvailable();
    }

    public List<BookDto> handleSearch(String query) {
        return books.search(query);
    }

    public MemberDto handleRegister(MemberDto dto) {
        return members.register(dto);
    }

    public MemberDto handleFindMemberById(Long id) {
        return members.findById(id);
    }

    public List<LoanDto> handleGetActiveLoans(Long memberId) {
        return members.getActiveLoans(memberId);
    }

    public LoanDto handleBorrow(CreateLoanRequest request) {
        return loans.borrow(request.memberId(), request.bookId());
    }

    public LoanDto handleReturnBook(ReturnBookRequest request) {
        return loans.returnBook(request.loanId());
    }

    public List<LoanDto> handleFindOverdue() {
        return loans.findOverdue();
    }
}
