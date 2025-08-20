
package com.bharath;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class AddController {
	@GetMapping("/add")
    public String add(@RequestParam("num1") int num1,@RequestParam("num2") int  num2,Model m) {
	m.addAttribute("result",num1+num2 );
        return "display"; 
    }
}
