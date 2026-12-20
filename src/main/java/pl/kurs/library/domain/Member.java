package pl.kurs.library.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private Long id;
    private String name;
    private String email;
    private List<Loan> loans;
    private static final int MAX_ACTIVE_LOANS = 3;

    public Member(Long id, String name, String email, List<Loan> loans) {
        this.id = id;
        this.name = name;
        this.email = email;

        if (loans == null) {
            throw new IllegalArgumentException("LISTA NIE MOŻE BYĆ NULL");
        }
        this.loans = new ArrayList<>(loans);
    }

    public boolean canBorrow() {
        int notDone = 0;
        for (Loan loan : loans) {
            if (loan.getReturnedAt() == null) {
                notDone++;
            }
        }
        return notDone < MAX_ACTIVE_LOANS;
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }
}
