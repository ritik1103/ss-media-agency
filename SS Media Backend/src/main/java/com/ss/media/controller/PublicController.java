package com.ss.media.controller;



import com.ss.media.model.Service;
import com.ss.media.model.Testimonial;
import com.ss.media.repository.ServiceRepository;
import com.ss.media.repository.TestimonialRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PublicController {

    private final ServiceRepository serviceRepo;
    private final TestimonialRepository testimonialRepo;

    public PublicController(ServiceRepository serviceRepo,
                            TestimonialRepository testimonialRepo) {
        this.serviceRepo = serviceRepo;
        this.testimonialRepo = testimonialRepo;
    }

    @GetMapping("/services")
    public List<Service> services() {
        return serviceRepo.findAll();
    }

    @GetMapping("/testimonials")
    public List<Testimonial> testimonials() {
        return testimonialRepo.findAll();
    }
}


