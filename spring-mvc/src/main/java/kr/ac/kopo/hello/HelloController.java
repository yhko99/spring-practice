package kr.ac.kopo.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {

	@RequestMapping("/hello/hello.do")
	public ModelAndView hello() {
		
		ModelAndView mav = new ModelAndView("hello/hello"); // /WEB-INF/jsp/hello/hello.jsp
		mav.addObject("msg", "Hello SPRING MVC~~~");	// request 공유영역 등록
		
		return mav;
	}
}
