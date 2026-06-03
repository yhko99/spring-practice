package di.anno;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class CarMain {

	public static void main(String[] args) {
		
//		ApplicationContext context = new GenericXmlApplicationContext("classpath:di-anno01.xml");
		ApplicationContext context = new GenericXmlApplicationContext("classpath:di-anno02.xml");
		
		Car car = context.getBean("car", Car.class);
		car.prnTireBrand();
		
	}
}
