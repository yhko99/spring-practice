package kr.ac.kopo.form;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/form")
public class MemberController {

	@GetMapping("/joinForm.do")
	public String joinForm() {
		return "join/joinForm";
	}
	
	@PostMapping("/join.do")
	public String join(@ModelAttribute("member") MemberVO member) {
		
		System.out.println(member);
		
		
		return "join/memberInfo";
	}

/*
	@PostMapping("/join.do")
	public ModelAndView join(@RequestParam("id") String id,
			@RequestParam("password") String password, 
			@RequestParam("name") String name) {
		
		
		System.out.println(id);
		System.out.println(password);
		System.out.println(name);
		
		MemberVO member = new MemberVO();
		member.setId(id);
		member.setPassword(password);
		member.setName(name); 
		
		ModelAndView mav = new ModelAndView();
		// 공유영역 등록
		mav.addObject("member", member);
		// view 주소 등록
		mav.setViewName("join/memberInfo");
		
		return mav;
	}
*/
	
	/*
	@PostMapping("/join.do")
	public String join(@RequestParam("id") String id,
			@RequestParam("password") String password, 
			@RequestParam("name") String name,
			Model model) {
		
		
		System.out.println(id);
		System.out.println(password);
		System.out.println(name);
		
		MemberVO member = new MemberVO();
		member.setId(id);
		member.setPassword(password);
		member.setName(name); 
		
		// 공유영역 등록
		model.addAttribute("member", member);
		
		
		return "join/memberInfo";
	}
	*/
	
/*	
	@PostMapping("/join.do")
	public String join(@RequestParam("id") String id,
			@RequestParam("password") String password, 
			@RequestParam("name") String name,
			HttpServletRequest request) {
		
		
		System.out.println(id);
		System.out.println(password);
		System.out.println(name);
		
		MemberVO member = new MemberVO();
		member.setId(id);
		member.setPassword(password);
		member.setName(name); 
		
		// 공유영역 등록
		request.setAttribute("member", member);
		
		
		return "join/memberInfo";
	}
*/
/*	
	@PostMapping("/join.do")
	public String join(HttpServletRequest request) {
		
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		
		System.out.println(id);
		System.out.println(password);
		System.out.println(name);
		
		
		
		return "join/memberInfo";
	}
*/	
}












