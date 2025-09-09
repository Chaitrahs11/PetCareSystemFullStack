package com.siemens.BookingDayCare.repository;
import com.siemens.BookingDayCare.models.DaycareCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DaycareCenterRepository extends JpaRepository<DaycareCenter, Long> {
}

