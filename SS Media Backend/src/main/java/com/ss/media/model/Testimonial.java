package com.ss.media.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "testimonials")
public class Testimonial {
    @Id
    private String id;
    private String name;
    private String role;
    private String avatarUrl;
    private String text;
    private int rating;

    
}

