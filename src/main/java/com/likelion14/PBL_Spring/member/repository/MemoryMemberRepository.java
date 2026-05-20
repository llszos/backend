package com.likelion14.PBL_Spring.member.repository;

import com.likelion14.PBL_Spring.member.domain.role.Role;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


// Repository의 역할: 데이터를 메모리에 저장하고 꺼내오는 역할 (책장)
// 나중에 DB로 바꿔도 이 파일만 바꾸면 된다.

@Repository
public class MemoryMemberRepository implements MemberRepository{
    private List<Role> members = new ArrayList<>();

    // 저장
    @Override
    public void save(Role member) {
        members.add(member);
    }


    // 이름으로 찾기
    @Override
    public Role findByName(String name) {
        for (Role member : members ) {
            if (member.getName().equals(name)) {
                return member;
            }
        }
        return null;
    }

    // 전체 조회
    @Override
    public List<Role> findAll() {
        return members;
    }

    
    // 존재하는지 확인
    @Override
    public boolean existsByName(String name) {
        for (Role member : members) {
            if (member.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateByName(String name, Role role) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getName().equals(name)) {
                members.set(i, role);
                return;
            }
        }
    }

    @Override
    public boolean deleteMember(String name) {
        for (Role member : members) {
            if (member.getName().equals(name)) {
                members.remove(member);
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Role> findAllByName(String name) {
        List<Role> result = new ArrayList<>();

        for (Role member : members) {
            if (member.getName().contains(name)) {
                result.add(member);
            }
        }

        return result;
    }
}

