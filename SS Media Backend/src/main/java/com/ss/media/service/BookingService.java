package com.ss.media.service;

import com.ss.media.model.Booking;
import com.ss.media.repository.BookingRepository;
import org.springframework.stereotype.Service;
import com.ss.media.util.EmailTemplates;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EmailService emailService;

    public BookingService(BookingRepository bookingRepository,
                          EmailService emailService) {
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
    }

    public Booking createBooking(Booking booking) {

    booking.setStatus("PENDING");
    booking.setCreatedAt(LocalDateTime.now());

    Booking saved = bookingRepository.save(booking);

    emailService.sendHtmlEmail(
        booking.getEmail(),
        "Booking Confirmation - S&S Media Agency",
        EmailTemplates.bookingConfirmation(saved)
    );

    return saved;
}
}
