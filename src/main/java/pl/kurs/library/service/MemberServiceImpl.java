package pl.kurs.library.service;

import pl.kurs.library.domain.Loan;
import pl.kurs.library.domain.Member;
import pl.kurs.library.dto.LoanDto;
import pl.kurs.library.dto.MemberDto;
import pl.kurs.library.exception.MemberNotFoundException;
import pl.kurs.library.repository.MemberRepository;

import java.util.ArrayList;
import java.util.List;

public class MemberServiceImpl implements MemberService {

    private final MemberRepository members;
    public MemberServiceImpl(MemberRepository members) {
        this.members = members;
    }

    private LoanDto toDto(Loan loan) {
        return new LoanDto(loan.getId(), loan.getBook().getId(), loan.getMember().getId(), loan.getBorrowedAt(), loan.getDueDate(), loan.getReturnedAt(), loan.isOverdue());
    }

    @Override
    public MemberDto register(MemberDto memberDto) {
        Member member = new Member(memberDto.id(), memberDto.name(), memberDto.email(), new ArrayList<>());
        Member saved = members.save(member);
        return toDto(saved);
    }

    @Override
    public MemberDto findById(Long id) {
        Member member = members.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("BRAK CZŁONKA O DANYM ID: " + id));
        return toDto(member);
    }

    @Override
    public List<LoanDto> getActiveLoans(Long memberId) {
        Member member = members.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException("BRAK CZŁONKA O NR. ID: " + memberId));
        return member.getLoans().stream()
                .filter(loan -> loan.getReturnedAt() == null)
                .map(loan -> toDto(loan))
                .toList();
    }

    private MemberDto toDto(Member member) {
        return new MemberDto(member.getId(), member.getName(), member.getEmail());
    }
}
