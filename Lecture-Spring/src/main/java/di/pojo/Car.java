package di.pojo;

public class Car {

	private Tire tire;
	
	public Car() {
//		tire = new HankookTire();
//		tire = new KumhoTire();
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
