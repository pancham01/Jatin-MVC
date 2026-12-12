package learning.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class WelcomeController {

	@RequestMapping("/")
	public String hello() {
		System.out.println("WelcomeController.hello()");
		return "index11";
	}

	@RequestMapping("/welcome")
	public String greet() {
		System.out.println("WelcomeController.greet()");
		return "welcome";
	}

	@RequestMapping("/setCookie")
	public String setCookie(HttpServletResponse response,Model model) {
		
		
		Cookie cookie = new Cookie("myCookie", "sensitiveData");
		
		cookie.setMaxAge(20);
		
		response.addCookie(cookie);

		return "redirect:/getCookie";
	}

	
	
	@RequestMapping("/getCookie")
	public String adminLogIn(@CookieValue(name = "myCookie", defaultValue = "defaultValue") String cookie, Model model) {
		System.out.println("WelcomeController.adminLogIn()");

		model.addAttribute("myCookie", cookie);

		return "cookie";
	}

}
