package com.likelion14.PBL_Spring.member.domain;

public enum RoleType {
// enum = 미리 정해진 값들만 사용할 수 있는 특별한 타입

    // 각각 "아기사자", "운영진" 이라는 displayName을 가짐
    LION("아기사자"),
    STAFF("운영진");

    private final String displayName;

    RoleType(String displayName) {
        this.displayName = displayName;     // ex. LION("아기사자") → displayName = "아기사자" 로 저장됨
    }


    // displayName 필드가 private이라서 외부에서 직접 접근 x
    // getDisplayName() 통해서 가능
    public String getDisplayName() {
        return displayName;
    }
}
