package di.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class CarMain {

	public static void main(String[] args) {
		
		ApplicationContext context = new GenericXmlApplicationContext("classpath:di-xml01.xml");
		
		/*
		// 방법1
		Tire tire = context.getBean("tire", Tire.class);
		Car car = context.getBean("car", Car.class);
		car.setTire(tire);
		*/
		
		Car car = context.getBean("car2", Car.class);
		
		car.prnTireBrand();
	}
}
