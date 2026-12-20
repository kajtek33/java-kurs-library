package pl.kurs.library;

import pl.kurs.library.controller.LibraryController;
import pl.kurs.library.dto.*;
import pl.kurs.library.exception.LoanLimitExceededException;
import pl.kurs.library.repository.*;
import pl.kurs.library.service.*;

public class Application {
    public static void main(String[] args) {
        BookRepository books = new InMemoryBookRepository();
        MemberRepository members = new InMemoryMemberRepository();
        LoanRepository loans = new InMemoryLoanRepository();

        BookService bookService = new BookServiceImpl(books);
        MemberService memberService = new MemberServiceImpl(members);
        LoanService loanService = new LoanServiceImpl(books, members, loans);

        LibraryController libraryController = new LibraryController(bookService, memberService, loanService);

        BookDto book = libraryController.handleAddBook(new BookDto(1L, "123", "MYSZ", "JAN", 2000, 1));
        System.out.println("DODANA KSIĄŻKA: " + book);

        MemberDto member = libraryController.handleRegister(new MemberDto(1L, "ADAM", "ADAM@GMAIL.PL"));

        System.out.println("DODANY CZŁONEK: " + member);
        System.out.println("ZNALEZIONO PO ISBN: " + libraryController.handleFindByIsbn("123"));
        System.out.println("DOSTĘPNE: " + libraryController.handleFindAvailable());
        System.out.println("WYSZUKANE: " + libraryController.handleSearch("mysz"));

        libraryController.handleBorrow(new CreateLoanRequest(1L, 1L));

        System.out.println("AKTYWNE WYPOŻYCZENIA: " + libraryController.handleGetActiveLoans(1L));
        System.out.println("KSIĄŻKA PO WYPOŻYCZENIU: " + libraryController.handleFindByIsbn("123"));

        try {
            libraryController.handleBorrow(new CreateLoanRequest(1L, 1L));
        } catch (RuntimeException e) {
            System.out.println("BŁĄD " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        try {
            libraryController.handleBorrow(new CreateLoanRequest(99L, 1L));
        } catch (RuntimeException e) {
            System.out.println("BŁĄD " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        try {
            libraryController.handleBorrow(new CreateLoanRequest(1L, 99L));
        } catch (RuntimeException e) {
            System.out.println("BŁĄD " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("ZWROT: " + libraryController.handleReturnBook(new ReturnBookRequest(1L)));
        System.out.println("KSIĄŻKA PO ZWROCIE: " + libraryController.handleFindByIsbn("123"));

        try {
            libraryController.handleReturnBook(new ReturnBookRequest(1L));
        } catch (IllegalStateException e) {
            System.out.println("BŁĄD " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("KSIĄŻKA PO NIEUDANYM ZWROCIE: " + libraryController.handleFindByIsbn("123"));
        libraryController.handleAddBook(new BookDto(2L, "456", "KLAWIATURA", "ANNA", 2010, 5));

        System.out.println("WYPOŻYCZENIE: " + libraryController.handleBorrow(new CreateLoanRequest(1L, 2L)));
        System.out.println("WYPOŻYCZENIE: " + libraryController.handleBorrow(new CreateLoanRequest(1L, 2L)));
        System.out.println("WYPOŻYCZENIE: " + libraryController.handleBorrow(new CreateLoanRequest(1L, 2L)));
        System.out.println("AKTYWNE WYPOŻYCZENIA: " + libraryController.handleGetActiveLoans(1L));

        try {
            libraryController.handleBorrow(new CreateLoanRequest(1L, 2L));
        } catch (LoanLimitExceededException e) {
            System.out.println("BŁĄD " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("KSIĄŻKA PO ODRZUCONYM WYPOŻYCZENIU: " + libraryController.handleFindByIsbn("456"));
        System.out.println("PRZETERMINOWANE: " + libraryController.handleFindOverdue());
    }
}
