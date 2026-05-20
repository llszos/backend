package com.likelion14.PBL_Spring.member.controller;

import com.likelion14.PBL_Spring.member.domain.role.Lion;
import com.likelion14.PBL_Spring.member.domain.role.Role;
import com.likelion14.PBL_Spring.member.domain.role.Staff;
import com.likelion14.PBL_Spring.member.dto.*;
import com.likelion14.PBL_Spring.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // POST /members/lions : lion 등록 (Create)
    @Operation(summary = "Lion(아기사자) 등록")
    @PostMapping("/lions")
    public ResponseEntity<LionResponse> createLion(@RequestBody LionCreateRequest request) {
        Role lion = memberService.createLion(request);
        if (lion == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(LionResponse.from((Lion) lion));

    }

    // POST /members/staffs : staff 등록 (Create)
    @Operation(summary = "Staff(운영진) 등록")
    @PostMapping("/staffs")
    public ResponseEntity<StaffResponse> createStaff(@RequestBody StaffCreateRequest request) {
        Role staff = memberService.createStaff(request);
        if (staff == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(StaffResponse.from((Staff) staff));
    }

    // GET /members/{name} : 단건 조회 (Read)
    @Operation(summary = "이름으로 단일 멤버 조회")
    @GetMapping("/{name}")
    public ResponseEntity<?> getMember(@PathVariable String name) {
        // ? = "뭐가 들어갈지 미리 확정 못해"
        // 왜냐면 Lion이면 LionResponse, Staff면 StaffResponse가 들어오니까

        Role member = memberService.searchByName(name);
        if (member == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toResponse(member));
    }

    // Get /members: 전체 멤버 조회 요청
    @Operation(summary = "전체 멤버 조회 또는 이름으로 검색")
    @GetMapping("")
    public ResponseEntity<List<Object>> getAllMembers(@RequestParam(required = false) String name) {


        List<Object> response = new ArrayList<>();

        // GET /members : ?name= 없이 온 경우 → 전체 조회
        if (name == null) {
            List<Role> members = memberService.getAllMembers();
            for (Role member : members) {
                response.add(toResponse(member));
                // Lion이면 LionResponse, Staff면 StaffResponse로 변환해서 담기
            }
        } else {    // GET /members?name=홍길동 : ?name= 있는 경우 → 이름 검색
            List<Role> members = memberService.findAllByName(name);
            for (Role member : members) {
                response.add(toResponse(member));
                // 위와 동일: Lion이면 LionResponse, Staff면 StaffResponse로 변환해서 담기
            }
        }

        return ResponseEntity.ok(response);

    }

    private Object toResponse(Role role) {
    // Object  = 반환 타입이 뭐든 될 수 있음 (LionResponse도 되고 StaffResponse도 되고)

        if (role instanceof Lion lion) {
            return LionResponse.from(lion);
        } else if (role instanceof Staff staff) {
            return StaffResponse.from(staff);
        }
        return role;
    }

    @Operation(summary = "Lion 정보 수정")
    @PutMapping("/lions/{name}")
    public ResponseEntity<LionResponse> updatelion(@PathVariable String name,
                                                   @RequestBody LionUpdateRequest request) {
        Role updated = memberService.updateLion(name, request);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(LionResponse.from((Lion) updated));
    }

    @Operation(summary = "Staff 정보 수정")
    @PutMapping("/staffs/{name}")
    public ResponseEntity<StaffResponse> updateStaff(@PathVariable String name,
                                                   @RequestBody StaffUpdateRequest request) {
        Role updated = memberService.updateStaff(name, request);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(StaffResponse.from((Staff) updated));
    }

    @Operation(summary = "멤버 삭제")
    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteMember(@PathVariable String name) {
        boolean success = memberService.deleteMember(name);
        if (!success) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}
