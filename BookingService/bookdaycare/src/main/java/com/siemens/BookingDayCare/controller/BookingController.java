package com.siemens.BookingDayCare.controller;

import com.siemens.BookingDayCare.models.Booking;
import com.siemens.BookingDayCare.models.DaycareCenter;
import com.siemens.BookingDayCare.repository.BookingRepository;
import com.siemens.BookingDayCare.repository.DaycareCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/daycare/bookings")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*")
public class BookingController {

    @Autowired
    private BookingRepository repo;

    @Autowired
    private DaycareCenterRepository daycareCenterRepository;

    @GetMapping("/me")
    public List<Booking> myBookings(@RequestHeader(value = "X-User-Name", required = false) String username) {
        if (username != null) {
            return repo.findByOwnerUsername(username);
        }
        return repo.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking book(@RequestHeader(value = "X-User-Name", required = false) String username,
                        @RequestBody Booking bookingRequest) {

        Long centerId = bookingRequest.getDaycareCenter().getId();
        DaycareCenter center = daycareCenterRepository.findById(centerId)
                .orElseThrow(() -> new RuntimeException("Invalid daycare center"));

        bookingRequest.setDaycareCenter(center);
        if (username != null) {
            bookingRequest.setOwnerUsername(username);
        }
        return repo.save(bookingRequest);
    }

    @GetMapping("/daycare/centers")
    public List<DaycareCenter> getAllCenters() {
        return daycareCenterRepository.findAll();
    }

    @PostMapping("/{id}/pay")
    public String pay(@PathVariable Long id) {
        Booking b = repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        return "Payment simulated for booking " + id;
    }
}
