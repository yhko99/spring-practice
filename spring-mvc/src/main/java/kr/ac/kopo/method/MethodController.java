package kr.ac.kopo.method;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RequestMapping("/method")
@Controller
public class MethodController {

//	@RequestMapping(value="/method/method.do", method=RequestMethod.GET)
	@GetMapping("/method.do")
	public String callGet() {

		return "method/methodForm";
	}
	
//	@RequestMapping(value="/method/method.do", method = RequestMethod.POST)
	@PostMapping("/method.do")
	public String callPost() {
		
		return "method/methodProcess";
	}
}
