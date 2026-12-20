package pl.kurs.library.service;

import pl.kurs.library.dto.LoanDto;
import pl.kurs.library.dto.MemberDto;

import java.util.List;

public interface MemberService {
    MemberDto register(MemberDto memberDto);
    MemberDto findById(Long id);
    List<LoanDto> getActiveLoans(Long memberId);
}
