package di.java;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car {

	@Autowired
	@Qualifier("kumho")
	private Tire tire;
	
	public Car() {
		System.out.println("Car() 호출...");
	}
	
	public Car(Tire tire) {
		this.tire = tire;
	}
	
	public void setTire(Tire tire) {
		this.tire = tire;
	}

	public void prnTireBrand() {
		System.out.println("장착된 타이어 : " + tire.getTireBrand());
	}
}
