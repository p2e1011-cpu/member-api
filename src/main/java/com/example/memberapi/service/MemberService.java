package com.example.memberapi.service;

import com.example.memberapi.dto.MemberCreateRequest;
import com.example.memberapi.dto.MemberResponse;
import com.example.memberapi.entity.Member;
import com.example.memberapi.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    public MemberResponse create(MemberCreateRequest request) {
        Member member = Member.create(
                request.getName(),
                request.getAge(),
                request.getMbti()
        );

        return MemberResponse.from(memberRepository.save(member));
    }

    public MemberResponse findById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("존재하지 않는 팀원입니다. id=" + id)
                );
        return MemberResponse.from(member);
    }
}
