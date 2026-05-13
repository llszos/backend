package com.likelion14.PBL_Spring.member.service;

import com.likelion14.PBL_Spring.member.domain.role.Role;
import com.likelion14.PBL_Spring.member.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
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

    public boolean register(Role member) {
        if (repository.existsByName(member.getName())) {
            return false;
        }
        repository.save(member);
        return true;
    }

    public Role searchByName(String name) { return repository.findByName(name); }

    public List<Role> getAllMembers() { return repository.findAll(); }

    public boolean isEmpty() { return repository.findAll().isEmpty(); }
}

