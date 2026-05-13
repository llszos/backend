package com.likelion14.PBL_Spring;

import com.likelion14.PBL_Spring.member.service.MemberService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


/*
@SpringBootApplication 어노테이션 의미
: "이 클래스가 있는 패키지랑 그 하위 패키지를 전부 뒤져서,
   @Configuration, @Service, @Repository, @Controller
   붙은 클래스들 전부 찾아줘"

-> AppConfig 클래스에 @Configuration 있어서 스프링이 자동으로 찾아서 읽는 것.
*/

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

@SpringBootApplication
public class PblSpringApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(PblSpringApplication.class, args);

		// Bean 가져오기 테스트
		MemberService service = context.getBean(MemberService.class);
		System.out.println("서비스 가져오기 성공: " + service);

		System.out.println("\n=== 자동 주입: 등록된 Bean 목록 ===");
		for(String beanName : context.getBeanDefinitionNames()) {
			System.out.println("Bean: " + beanName);
		}
	}
}

