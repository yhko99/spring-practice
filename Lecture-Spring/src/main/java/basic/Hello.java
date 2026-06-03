package basic;

public class Hello {
	
	private String msg;
	
	public Hello() {
		System.out.println("Hello 인스턴스 객체 생성...");
		msg = "Hello...";
	}
	
	public void prnMsg() {
		System.out.println("msg : " + msg);
	}
	
}
