package kr.ac.kopo.body;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.ac.kopo.form.MemberVO;

@RequestMapping("/ajax")
@RestController
public class ResBodyController {

//	@ResponseBody
	@GetMapping("/resBody.do")
	public String resStringBody() {
		return "OK, 성공";
	}
	
//	@ResponseBody
	@GetMapping("/resBody.json")
	public Map<String, String> resJsonBody() {
		Map<String, String> result = new HashMap<String, String>();
		result.put("id", "hong");
		result.put("name", "홍길동");
		result.put("addr", "경기도 성남시 수정구");
		return result;
	}
	
//	@ResponseBody
	@GetMapping("/resBodyVO.json")
	public MemberVO resJsonVOBody() {
		
		MemberVO member = new MemberVO();
		member.setId("hong");
		member.setName("홍길동");
		member.setPassword("1234");
		
		return member;
		
	}
	
//	@ResponseBody
	@GetMapping("/resBodyListVO.json")
	public List<MemberVO> resJsonListVOBody() {
		
		MemberVO member = new MemberVO();
		member.setId("hong");
		member.setName("홍길동");
		member.setPassword("1234");
		
		List<MemberVO> memberList = new ArrayList<>();
		memberList.add(member);
		memberList.add(member);
		memberList.add(member);
		memberList.add(member);
		
		return memberList;
		
	}
}














