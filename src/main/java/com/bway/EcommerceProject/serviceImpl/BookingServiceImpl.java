package com.bway.EcommerceProject.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bway.EcommerceProject.model.Booking;
import com.bway.EcommerceProject.model.Product;
import com.bway.EcommerceProject.model.Userdetails;
import com.bway.EcommerceProject.repository.Bookingrepository;
import com.bway.EcommerceProject.repository.Productrepository;
import com.bway.EcommerceProject.repository.Userrepository;
import com.bway.EcommerceProject.service.BookingService;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService{
	
	 @Autowired
	    private Bookingrepository bookingRepository;

	    @Autowired
	    private Productrepository productRepository;

	    @Autowired
	    private Userrepository userDetailsRepository;

	@Transactional
	@Override
	public Booking bookProduct(Long userId, Long productId, LocalDate startDate, LocalDate endDate) {
		
		  Userdetails user = userDetailsRepository.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        Product product = productRepository.findByIdAndIsBookedFalse(productId)
	                .orElseThrow(() -> new RuntimeException("Product is not available"));

	        // Create booking
	        Booking booking = new Booking();
	        booking.setUser(user);
	        booking.setProduct(product);
	        booking.setStartDate(startDate);
	        booking.setEndDate(endDate);
	        booking.setActive(true);

	        // Update product status
	        product.setBooked(true);
	        productRepository.save(product);

	        return bookingRepository.save(booking);
	    }
		
	
	@Transactional
	@Override
	public void cancelBooking(Long bookingId) {
		
		 Booking booking = bookingRepository.findById(bookingId)
	                .orElseThrow(() -> new RuntimeException("Booking not found"));

	        // Mark booking as inactive
	        booking.setActive(false);

	        // Make product available again
	        Product product = booking.getProduct();
	        product.setBooked(false);
	        productRepository.save(product);

	        bookingRepository.save(booking);
		
	}

	
	@Override
	public List<Booking> getUserBookings(Long userId) {
		
		return bookingRepository.findByUserId(userId);
		
	}

}
