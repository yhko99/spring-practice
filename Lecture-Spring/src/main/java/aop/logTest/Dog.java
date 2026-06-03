package aop.logTest;

import org.springframework.stereotype.Component;

@Component
public class Dog {

	public void info() {
		System.out.println("Dog info() 메소드 실행...");
	}
}
