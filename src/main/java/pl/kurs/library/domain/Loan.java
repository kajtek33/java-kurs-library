package pl.kurs.library.domain;

import java.time.LocalDate;

public class Loan {
    private Long id;
    private Book book;
    private Member member;
    private LocalDate borrowedAt;
    private LocalDate dueDate;
    private LocalDate returnedAt;

    public Loan(Long id, Book book, Member member, LocalDate borrowedAt, LocalDate dueDate, LocalDate returnedAt) {
        this.id = id;
        this.book = book;
        this.member = member;
        this.borrowedAt = borrowedAt;
        this.dueDate = dueDate;
        this.returnedAt = returnedAt;
    }

    public boolean isOverdue() {
         return dueDate.isBefore(LocalDate.now()) && returnedAt == null;
    }

    public void markReturned() {
        if (returnedAt != null) {
            throw new IllegalStateException("WYPOZYCZENIE ZOSTAŁO JUZ ZWRÓCONE: " + returnedAt);
        }
        returnedAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getBorrowedAt() {
        return borrowedAt;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnedAt() {
        return returnedAt;
    }
}
