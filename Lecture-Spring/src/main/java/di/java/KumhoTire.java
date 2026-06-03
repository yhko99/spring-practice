package di.java;

import org.springframework.stereotype.Component;

@Component("kumho")
public class KumhoTire implements Tire {

	@Override
	public String getTireBrand() {
		return "금호타이어";
	}

}
