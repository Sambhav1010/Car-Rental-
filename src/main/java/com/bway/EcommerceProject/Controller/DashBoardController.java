package com.bway.EcommerceProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bway.EcommerceProject.service.ProductAtDbService;
import com.bway.EcommerceProject.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashBoardController {
	@Autowired
	ProductService prod;
	
	@Autowired
	ProductAtDbService prods;
	
	@GetMapping("/")
	public String getdashboard(Model model) {
		
		model.addAttribute("productlisttt",prod.getDashboardProducts());
		return "redirect:/homemethod";
	}

	@GetMapping("/aboutmethod")
	public String getabout() {
		
		return "about";
	}
	
	@GetMapping("/newdb")
	public String newdbcheck() {
		
		return "checkdb";
	}
	@GetMapping("/allcars")
	public String getallCars(Model model, HttpSession session) {
		
		if(session.getAttribute("validuser")==null) {
			return"login";
		}
		model.addAttribute("allcars",prod.getAllProduct());
		return "allcars";
	}
}
