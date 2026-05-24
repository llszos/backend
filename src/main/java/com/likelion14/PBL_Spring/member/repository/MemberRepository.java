package com.likelion14.PBL_Spring.member.repository;

import com.likelion14.PBL_Spring.member.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;


// JpaRepository를 상속받아서 기본 CRUD 기능을 자동으로 제공받음
//<Member, Long> → Member 엔티티를 다루고, PK 타입은 Long
public interface MemberRepository extends JpaRepository<Member, Long> {

    // Optional = "값이 없을 수도 있다"는 걸 명시적으로 표현해서 없는 경우를 강제로 처리하게 만들어줌
    // 찾는 멤버가 없을 수도 있으니 null 대신 Optional로 감쌈
    Optional<Member> findByName(String name);   // 이름으로 멤버를 찾아서 반환
    boolean existsByName(String name);

    @Query("SELECT m FROM Member m WHERE m.name = :name")
    Optional<Member> findByNameUsingJpql(String name);
}

