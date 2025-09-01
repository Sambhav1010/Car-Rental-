package com.bway.EcommerceProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bway.EcommerceProject.model.Userdetails;
import com.bway.EcommerceProject.service.EmailService;
import com.bway.EcommerceProject.service.ProductAtDbService;
import com.bway.EcommerceProject.service.ProductService;
import com.bway.EcommerceProject.service.Userserv;

import jakarta.servlet.http.HttpSession;


@Controller
public class Ucontroller {
	
	@Autowired
	private Userserv userservice;
	
	@Autowired
	private EmailService emailserv;
	
	@Autowired
	private ProductService ps;
	
	
	
	@GetMapping("/signinmethod")
	public String getlogin() {
		
		return "Login";
	}
	
	@PostMapping("/signinmethod")
	public String postlogin(@ModelAttribute Userdetails user, Model model, HttpSession session) {
		
		Userdetails usr=userservice.login(user.getUsername(), user.getPassword());
		
		if(usr!=null) {
			
			session.setAttribute("validuser", usr);
			session.setMaxInactiveInterval(2000);
			return "redirect:/homemethod";
		}
		model.addAttribute("error","User not found");
		
		return"Login";
		
	}
	
	@GetMapping("/signupmethod")
	public String getsignup()
	{
		return "Signup";
	}
	
	@PostMapping("/signupmethod")
	public String postSignup(@ModelAttribute Userdetails user) {
		
		userservice.signup(user);
		return "Login";
	}
	
	@GetMapping("/contactmethod")
	public String getContact(HttpSession session) {
		
		if(session.getAttribute("validuser")==null) {
			return "Login";
		}
		return "Contact";
	}
	
	@GetMapping("/homemethod")
	public String getHome(Model model) {
		
		model.addAttribute("productlisttt",ps.getDashboardProducts());
		
		return "Dashboard";
	}
	
	@PostMapping("/car/book")
	public String getEmailConfirmation(HttpSession session) {
		
		Userdetails user= (Userdetails) session.getAttribute("validuser");
		if(user!=null) {
			String email=user.getEmail();
			emailserv.getEmail(email);
			
		}
		
		return "redirect:/homemethod";
		
	}
	@RequestMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate(); // Remove user session
	    return "redirect:/homemethod"; // Redirect to login
	}

}

