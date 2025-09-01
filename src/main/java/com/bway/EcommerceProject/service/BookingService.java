package com.bway.EcommerceProject.service;

import java.time.LocalDate;
import java.util.List;

import com.bway.EcommerceProject.model.Booking;

public interface BookingService {
	    Booking bookProduct(Long userId, Long productId, LocalDate startDate, LocalDate endDate);
	    void cancelBooking(Long bookingId);
	    List<Booking> getUserBookings(Long userId);
	}


