package com.bway.EcommerceProject.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bway.EcommerceProject.model.Booking;
import com.bway.EcommerceProject.model.Userdetails;
import com.bway.EcommerceProject.repository.Bookingrepository;
import com.bway.EcommerceProject.service.BookingService;

import jakarta.servlet.http.HttpSession;

@Controller
public class BookingController {
	
	@Autowired
	private BookingService bookingserv;
	
	@Autowired
	private Bookingrepository bookingRepository;

	@PostMapping("/book")
	public String bookProduct(@RequestParam Long userId, // Change Long to Integer
	                          @RequestParam Long productId,
	                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	                          RedirectAttributes redirectAttributes) {
	    try {
	        bookingserv.bookProduct(userId, productId, startDate, endDate);
	        redirectAttributes.addFlashAttribute("message", "Product booked successfully!");
	    } catch (Exception e) {
	        redirectAttributes.addFlashAttribute("error", e.getMessage());
	    }
	    return "redirect:/homemethod";
	}

    @GetMapping("/mybookings")
    public String showMyBookings(HttpSession session, Model model) {
        // Get logged-in user from session using "validUser"
        Userdetails validUser = (Userdetails) session.getAttribute("validuser");

        if (validUser != null) {
            // Fetch bookings for the logged-in user
            List<Booking> bookings = bookingRepository.findByUserId(validUser.getId());
            model.addAttribute("bookings", bookings);
        } else {
            model.addAttribute("bookings", null); // No bookings if not logged in
        }

        return "Bookinglist";
    }
	
	
}
