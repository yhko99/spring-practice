package basic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class HelloMain {

	public static void main(String[] args) {
		
		ApplicationContext context = new GenericXmlApplicationContext("classpath:beanContainer.xml");
		
		Hello hello = context.getBean("hello", Hello.class);
		
//		Hello hello = new Hello();
//		hello.prnMsg();
	}
}
