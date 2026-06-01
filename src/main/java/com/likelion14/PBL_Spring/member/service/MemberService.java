package com.likelion14.PBL_Spring.member.service;

import com.likelion14.PBL_Spring.member.domain.Member;
import com.likelion14.PBL_Spring.member.domain.RoleType;
import com.likelion14.PBL_Spring.member.dto.LionCreateRequest;
import com.likelion14.PBL_Spring.member.dto.LionUpdateRequest;
import com.likelion14.PBL_Spring.member.dto.StaffCreateRequest;
import com.likelion14.PBL_Spring.member.dto.StaffUpdateRequest;
import com.likelion14.PBL_Spring.member.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/*
Service의 역할: 비즈니스 로직 담당 (사서)

ex. "회원 등록" 이라는 기능을 보면:
    이미 같은 이름의 회원이 있는지 확인하고
    없으면 저장하고, 있으면 false 반환
-> 이 판단과 처리 과정이 비즈니스 로직

 */

@Service
public class MemberService {

    /*
    그런데 Service가 직접 데이터를 저장하진 않음.
    저장은 Repository한테 시킴.
    -> Service는 Repository가 반드시 필요함
    -> 그래서 생성자에서 repository를 받는 것
     */

    private final MemberRepository repository;

    // @Autowired
    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    // 이름으로 검색
    public Member searchByName(String name) {
        return repository.findByName(name).orElse(null);
    }

    // 전체 조회
    public List<Member> getAllMembers() {
        return repository.findAll();
    }

    // ID로 조회
    public Member findById(Long id) {
        return repository.findById(id).orElse(null);  // 없으면 null 반환
    }

    // 삭제
    public boolean deleteMember(Long id) {
        if (!repository.existsById(id)) {    // id로 멤버가 존재하는지 확인
            return false;                    // 없으면 false 반환
        }
        repository.deleteById(id);           // DB에서 삭제
        return true;                         // 성공하면 true 반환
    }

    // 이름 등록
    public Member createLion(LionCreateRequest request) {

        if (repository.existsByName(request.getName())) {
            return null;
        }

        Member member = Member.builder()
                .name(request.getName())
                .major(request.getMajor())
                .generation(request.getGeneration())
                .part(request.getPart())
                .roleType(RoleType.LION)
                .studentId(request.getStudentId())
                .position(null)
                .build();

        return repository.save(member);
    }

    public Member createStaff(StaffCreateRequest request) {

        if (repository.existsByName(request.getName())) {
            return null;
        }

        Member member = new Member(request.getName(), request.getMajor(), request.getGeneration(),
                request.getPart(), RoleType.STAFF, null, request.getPosition());

        return repository.save(member);
    }

    public Member updateLion(Long id, LionUpdateRequest request) {

        Member member = repository.findById(id).orElse(null);   // id로 멤버 찾기, 없으면 null

        if (member == null) {
            return null;        // 해당 id의 멤버가 없으면 null 반환
        }

        // 기본 정보 수정: 기존 멤버를 찾아서 값만 바꿈
        member.updateInfo(request.getMajor(), request.getGeneration(), request.getPart());
        member.updateStudentId(request.getStudentId());     // 학번 수정
        return repository.save(member);                     //  수정된 멤버를 DB에 저장 후 반환
    }

    public Member updateStaff(Long id, StaffUpdateRequest request) {

        Member member = repository.findById(id).orElse(null);   // id로 멤버 찾기, 없으면 null

        if (member == null) {
            return null;        // 해당 id의 멤버가 없으면 null 반환
        }

        // 기본 정보 수정: 기존 멤버를 찾아서 값만 바꿈
        member.updateInfo(request.getMajor(), request.getGeneration(), request.getPart());
        member.updatePosition(request.getPosition());       // 직책 수정
        return repository.save(member);                     //  수정된 멤버를 DB에 저장 후 반환
    }
}

