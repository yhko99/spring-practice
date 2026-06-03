package aop.pojo;

// 공통사항 분리
public class Action {

	public static void gotoOffice() {
		System.out.println("출근을 한다...");
	}
	
	public static void getoffOffice() {
		System.out.println("퇴근을 한다...");
	}
}
