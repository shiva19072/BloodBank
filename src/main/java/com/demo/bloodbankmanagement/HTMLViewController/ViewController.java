package com.demo.bloodbankmanagement.HTMLViewController;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.demo.bloodbankmanagement.SecureLogin.CustomUserPrincipal;
//import org.springframework.web.bind.annotation.RequestMapping;




@Controller
public class ViewController {
	
//	@GetMapping({"/", "/index"})
//    public String index() {
//        return "index"; // Returns index.html from the templates folder
//    }
	 @GetMapping("/")
	    public String root() {
	        return "redirect:/index"; // Redirect root to index
	    }

	    @GetMapping("/index")
	    public String index() {
	        return "index"; // Looks for templates/index.html
	    }
	
	@GetMapping({"/loginpage"})
	public String loginpage() {
		return "loginpage";
	}
	
	@GetMapping({"/register"})
	public String register() {
		return "register";
	}
	
	@GetMapping({"/adminregister"})
	public String adminregister() {
		return "adminregister";
	}
	@GetMapping({"/genusers/genuserdashboard"})
	public String genusersdashboard(Model model, @AuthenticationPrincipal CustomUserPrincipal principal) {
		model.addAttribute("username", principal.getUsername());
		model.addAttribute("userId", principal.getCUserId());

		return "genusers/genuserdashboard";
	}
	
	
}
