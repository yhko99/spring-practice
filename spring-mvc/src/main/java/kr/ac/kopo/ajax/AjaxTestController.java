package kr.ac.kopo.ajax;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AjaxController {

   @GetMapping("/ajax/test01.do")
   public String test01() {
      return "ajax/test01";
   }

   @GetMapping("/ajax/test02.do")
   public String test02() {
      return "ajax/test02";
   }

   @GetMapping("/ajax/test03.do")
   public String test03Get() {
      return "ajax/test03";
   }

   @ResponseBody
   @PostMapping("/ajax/test03.do")
   public Map<String, Object> test03Post(@RequestParam("name") String name, @RequestParam("age") int age) {
      System.out.printf("name %s, age %d", name, age);
      Map<String, Object> map = new HashMap<>();
      map.put("name", name);
      map.put("age", age);
      return map;
   }
}
