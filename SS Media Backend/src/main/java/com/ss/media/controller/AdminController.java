package com.ss.media.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.media.model.Booking;
import com.ss.media.model.Enquiry;
import com.ss.media.repository.BookingRepository;
import com.ss.media.repository.EnquiryRepository;
import com.ss.media.service.EmailService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final BookingRepository bookingRepository;
    private final EnquiryRepository enquiryRepository;
    private final EmailService emailService;

    public AdminController(BookingRepository bookingRepository, EnquiryRepository enquiryRepository, EmailService emailService) {
        this.bookingRepository = bookingRepository;
        this.enquiryRepository = enquiryRepository;
        this.emailService = emailService;
    }

    @GetMapping("/bookings")
    public List<Booking> bookings() {
        return bookingRepository.findAll();
    }

    @PatchMapping("/bookings/{id}")
    public Booking updateStatus(@PathVariable String id, @RequestBody Map<String,String> req) {
        Booking b = bookingRepository.findById(id).orElseThrow();
        b.setStatus(req.get("status"));
        return bookingRepository.save(b);
    }

    @GetMapping("/enquiries")
    public List<Enquiry> enquiries() {
        return enquiryRepository.findAll();
    }

    @GetMapping("/stats")
    public Map<String, Long> stats() {
        return Map.of(
            "totalBookings", bookingRepository.count(),
            "totalEnquiries", enquiryRepository.count()
        );
    }

    @PatchMapping("/admin/bookings/{id}/reminder")
        public ResponseEntity<?> sendReminder(@PathVariable String id) {
        Booking booking = bookingRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Booking not found"));

        emailService.sendHtmlEmail(
                booking.getEmail(),
            "Reminder: Upcoming Booking - S&S Media Agency",
            """
            Hi %s,

            This is a reminder for your upcoming booking:

            📅 Date: %s
            ⏰ Time: %s
            🎬 Service: %s

            See you soon!

            S&S Media Agency
            """
            .formatted(
                booking.getName(),
                booking.getSelectedDate(),
                booking.getSelectedTime(),
                booking.getServiceType()
            )
        );

        return ResponseEntity.ok("Reminder sent");
    }

}

