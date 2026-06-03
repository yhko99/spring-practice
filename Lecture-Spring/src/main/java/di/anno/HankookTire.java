package di.anno;

import org.springframework.stereotype.Component;

@Component("hankook")
public class HankookTire implements Tire {

	@Override
	public String getTireBrand() {
		return "한국타이어";
	}

}
