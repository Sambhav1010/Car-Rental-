package com.bway.EcommerceProject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bway.EcommerceProject.model.Booking;

@Repository
public interface Bookingrepository extends JpaRepository<Booking, Long> {
	List<Booking> findByUserId(Long userId);
}

