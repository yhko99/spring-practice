package aop.java;

import org.aopalliance.intercept.Joinpoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Service;

// 공통사항 분리
@Service
@Aspect
public class Action {

	@Before("execution(* work())")
	public static void gotoOffice() {
		System.out.println("출근을 한다...");
	}
	
	@After("execution(* work())")
	public static void getoffOffice() {
		System.out.println("퇴근을 한다...");
	}
}
