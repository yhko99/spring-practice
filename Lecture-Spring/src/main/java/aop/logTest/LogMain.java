package aop.logTest;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LogMain {

	public static void main(String[] args) {
	
		ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
		Person p = context.getBean("person", Person.class);
		p.info("hello", 25);
		Dog d = context.getBean("dog", Dog.class);
		d.info();
	}
}
