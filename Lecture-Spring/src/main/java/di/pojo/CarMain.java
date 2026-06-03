package di.pojo;

public class CarMain {

	public static void main(String[] args) {
		
		Tire tire = new KumhoTire();
		
		/*
		//1. 생성자 주입
		Car car = new Car(tire);
		*/
		
		Car car = new Car();
		// 2. setter 주입
		car.setTire(tire);
		
		car.prnTireBrand();
		
	}
}
