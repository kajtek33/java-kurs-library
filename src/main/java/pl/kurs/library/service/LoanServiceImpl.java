package pl.kurs.library.service;

import pl.kurs.library.domain.Book;
import pl.kurs.library.domain.Loan;
import pl.kurs.library.domain.Member;
import pl.kurs.library.dto.LoanDto;
import pl.kurs.library.exception.BookNotFoundException;
import pl.kurs.library.exception.LoanLimitExceededException;
import pl.kurs.library.exception.LoanNotFoundException;
import pl.kurs.library.exception.MemberNotFoundException;
import pl.kurs.library.repository.BookRepository;
import pl.kurs.library.repository.LoanRepository;
import pl.kurs.library.repository.MemberRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class LoanServiceImpl implements LoanService {

    private final BookRepository books;
    private final MemberRepository members;
    private final LoanRepository loans;
    private final AtomicLong loanIdSequence = new AtomicLong(0);

    public LoanServiceImpl(BookRepository books, MemberRepository members, LoanRepository loans) {
        this.books = books;
        this.members = members;
        this.loans = loans;
    }

    @Override
    public LoanDto borrow(Long memberId, Long bookId) {
        Member member = members.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException("BRAK CZŁONKA O NR. ID: " + memberId));

        Book book = books.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("BRAK KSIĄŻKI O PODANYM ID: " + bookId));

        if (!member.canBorrow()) {
            throw new LoanLimitExceededException("CZŁONEK O PODANYM ID, NIE MOŻE WYPOŻYCZYĆ: " + memberId);
        }

        book.borrow();
        LocalDate today = LocalDate.now();
        Loan loan = new Loan(loanIdSequence.incrementAndGet(), book, member, today, today.plusDays(30), null);
        member.addLoan(loan);
        loans.save(loan);
        return toDto(loan);
    }

    @Override
    public LoanDto returnBook(Long loanId) {
        Loan loan = loans.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException("BRAK WYPOŻYCZENIA O DANYM ID: " + loanId));
        loan.markReturned();
        loan.getBook().returnBack();
        loans.save(loan);
        return toDto(loan);
    }

    @Override
    public List<LoanDto> findOverdue() {
        return loans.findAll().stream()
                .filter(loan -> loan.isOverdue())
                .map(loan -> toDto(loan))
                .toList();
    }

    private LoanDto toDto(Loan loan) {
        return new LoanDto(loan.getId(), loan.getBook().getId(), loan.getMember().getId(), loan.getBorrowedAt(), loan.getDueDate(), loan.getReturnedAt(), loan.isOverdue());
    }
}
