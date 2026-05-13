package com.likelion14.PBL_Spring.member.config;

import com.likelion14.PBL_Spring.member.repository.MemberRepository;
import com.likelion14.PBL_Spring.member.repository.MemoryMemberRepository;
import com.likelion14.PBL_Spring.member.service.MemberService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// @Configuration
public class AppConfig {

    @Bean
    public MemberRepository memberRepository() {
        return new MemoryMemberRepository();
    }

    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository());
    }
}


/*
SpringApplication.run()을 실행 후 내부 흐름

1. Appconfig 클래스에  @Configuration 붙어있네. 이게 목록표구나. 읽어볼게.
   -> @Bean이 두 개 있네. MemberRepository 하나, MemberService 하나 만들어야겠다

2. 객체를 직접 만들어서 저장. 스프링이 아래 코드를 내부적으로 대신 실행하는 것.
	// 스프링이 대신 이걸 실행
	MemberRepository repository = new MemoryMemberRepository();
	MemberService service = new MemberService(repository);

	// 그리고 창고(컨테이너)에 넣어둠.
	창고.put("memberRepository", repository);
	창고.put("memberService", service);

3. getBean()으로 꺼내기
	MemberService service = context.getBean(MemberService.class);
	"스프링아, 창고에서 MemberService 타입인 거 꺼내줘"
	"응, 여기 있어" → service 변수에 들어옴
 */