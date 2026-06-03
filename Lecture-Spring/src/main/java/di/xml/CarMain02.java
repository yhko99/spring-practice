package di.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class CarMain02 {

	public static void main(String[] args) {
		// 생성자 주입방식
		
		ApplicationContext context = new GenericXmlApplicationContext("classpath:di-xml02.xml");
		
		Car car = context.getBean("car", Car.class);
		car.prnTireBrand();
	}
}
