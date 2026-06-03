package aop.logTest;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogAspect {

	@Around("execution(* aop.logTest.*.*(..))")
	public void arroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
		long time = System.currentTimeMillis();
		Date d = new Date(time);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		if(joinPoint.getArgs().length != 0)
			System.err.println(Arrays.toString(joinPoint.getArgs()));
		System.out.println("[Arround 시작] : (" + sdf.format(d) + ")" + joinPoint.getSignature());
		joinPoint.proceed();
		System.out.println("[Arround 종료]");
		
	}
	

	@Around("execution(* playMovie()")   // playMovie(25, "A")   plyMovie(11, "A")
	public void arroundAge(ProceedingJoinPoint joinPoint) throws Throwable {
		int age = (Integer)(joinPoint.getArgs()[0]);
		if(age < 19) {
			System.out.println("미성년자입니다. 입장이 거부됩니다.");
		} else {
			joinPoint.proceed();
		}
	}
}










