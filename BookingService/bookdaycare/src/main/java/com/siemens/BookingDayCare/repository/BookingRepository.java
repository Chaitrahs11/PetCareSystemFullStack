package com.siemens.BookingDayCare.repository;


import com.siemens.BookingDayCare.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByOwnerUsername(String ownerUsername);
    List<Booking> findByDate(LocalDate date);
}
