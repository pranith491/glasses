package com.bickynani.gagles.repository;
import com.bickynani.gagles.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookingRepository extends JpaRepository<Booking, Long> {}
