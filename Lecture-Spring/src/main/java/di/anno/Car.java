package di.anno;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car {

	@Qualifier("hankook")
	@Autowired
	private Tire tire;
	
	public Car() {
		System.out.println("Car() 생성자 호출...");
	}
	
	//@Autowired
	public Car(Tire tire) {
		this.tire = tire;
		System.out.println("Car(Tire) 생성자 호출...");
	}
	
	/*
	@Autowired
	public Car(@Qualifier("hankook") Tire tire01, @Qualifier("kumho") Tire tire02) {
		System.out.println("Car(Tire, Tire) 생성자 호출...");
		System.out.println("tire01 : " + tire01.getTireBrand() + ", tire02 : " + tire02.getTireBrand());
		this.tire = tire01;
	}
	*/
	
	public Car(Tire tire, String msg) {
		System.out.println("Car(Tire, String) 생성자 호출...");
		System.out.println("tire : " + tire.getTireBrand() + ", msg : " + msg);
		
	}
	
	//@Autowired
	public void setTire(Tire tire) {
		this.tire = tire;
		System.out.println("setTire() 호출...");
	}

	public void prnTireBrand() {
		System.out.println("장착된 타이어 : " + tire.getTireBrand());
	}
}
