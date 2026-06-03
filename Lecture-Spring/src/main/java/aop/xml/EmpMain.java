package aop.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

/*
 	AOP : 공통관심사와 핵심관심사를 분리하여 작성, 실행시점에 공통관심사를 삽입하는 기술
 	
 	SPRING AOP 특징
 	1. Runtime기반
 	2. Proxy기반
 	3. 인터페이스기반
 */

public class EmpMain {

	public static void main(String[] args) {
		
		ApplicationContext context = new GenericXmlApplicationContext("aop-xml.xml");
		
		Employee e = context.getBean("designer", Employee.class);
		e.work();
		
		Employee e2 = context.getBean("programmer", Employee.class);
		e2.work();
	}
}














