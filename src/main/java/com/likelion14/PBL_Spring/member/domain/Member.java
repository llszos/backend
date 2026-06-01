package com.likelion14.PBL_Spring.member.domain;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Entity                     // 이 클래스를 DB 테이블과 연결 (JPA가 관리)
public class Member {

    @Id     // 이 필드가 기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // DB가 id 자동 증가
    private Long id;

    private String name;
    private String major;
    private String part;
    private int generation;

    @Enumerated(EnumType.STRING)        // Enum을 DB에 숫자가 아닌 문자열로 저장
    private RoleType roleType;

    private String studentId;
    private String position;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Assignment> assignments = new ArrayList<>();

    // 전체 필드 생성자
    @Builder
    public Member(String name, String major, int generation, String part,
                  RoleType roleType, String studentId, String position) {
        this.name = name;
        this.major = major;
        this.generation = generation;
        this.part = part;
        this.roleType = roleType;
        this.studentId = studentId;
        this.position = position;
    }

    // 수정용 메서드
    public void updateInfo(String major, int generation, String part) {
        this.major = major;
        this.generation = generation;
        this.part = part;
    }

    public void updateStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void updatePosition(String position) {
        this.position = position;
    }

}
