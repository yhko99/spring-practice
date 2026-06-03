package aop.logTest;

import org.springframework.stereotype.Component;

@Component
public class Person {

	public void info(String msg, int age) {
		System.out.println("Person info() 메소드 실행...");
		System.out.println("msg : " + msg);
	}
}
