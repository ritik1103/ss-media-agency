package com.ss.media.model;


import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
@Document(collection = "bookings")
public class Booking {
    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private String serviceType;
    private String message;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate selectedDate;

    private String selectedTime;

    private String status; // Pending, Confirmed, Cancelled
    
    private LocalDateTime createdAt;
}

