package com.likelion14.PBL_Spring.member.service;

import com.likelion14.PBL_Spring.member.domain.role.Lion;
import com.likelion14.PBL_Spring.member.domain.role.Role;
import com.likelion14.PBL_Spring.member.domain.role.Staff;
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

    public boolean register(Role member) {
        if (repository.existsByName(member.getName())) {
            return false;
        }
        repository.save(member);
        return true;
    }

    public Role searchByName(String name) {
        return repository.findByName(name);
    }

    public List<Role> getAllMembers() {
        return repository.findAll();
    }

    public boolean isEmpty() {
        return repository.findAll().isEmpty();
    }


    public Role createLion(LionCreateRequest request) {
        Lion lion = new Lion(request.getName(), request.getMajor(),
                request.getGeneration(), request.getPart(), request.getStudentId());

        if (repository.existsByName(request.getName())) {
            return null;
        }

        repository.save(lion);
        return lion;
    }

    public Role createStaff(StaffCreateRequest request) {
        Staff staff = new Staff(request.getName(), request.getMajor(),
                request.getGeneration(), request.getPart(), request.getPosition());

        if (repository.existsByName(request.getName())) {
            return null;
        }

        repository.save(staff);
        return staff;
    }

    public Role updateLion(String name, LionUpdateRequest request) {
        if (repository.findByName(name) == null) {
            return null;
        }

        Lion updated = new Lion(name, request.getMajor(),
                request.getGeneration(), request.getPart(), request.getStudentId());
        repository.updateByName(name, updated);
        return updated;
    }

    public Role updateStaff(String name, StaffUpdateRequest request) {
        if (repository.findByName(name) == null) {
            return null;
        }

        Staff updated = new Staff(name, request.getMajor(),
                request.getGeneration(), request.getPart(), request.getPosition());
        repository.updateByName(name, updated);
        return updated;
    }

    public boolean deleteMember(String name) {
        return repository.deleteMember(name);
    }

    public List<Role> findAllByName(String name) {
        return repository.findAllByName(name);
    }
}

