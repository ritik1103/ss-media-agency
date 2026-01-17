package com.ss.media.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.media.model.Enquiry;
import com.ss.media.repository.EnquiryRepository;

@RestController
@RequestMapping("/api/enquiries")
public class EnquiryController {

    private final EnquiryRepository repo;

    public EnquiryController(EnquiryRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Enquiry create(@RequestBody Enquiry enquiry) {
        enquiry.setStatus("New");
        return repo.save(enquiry);
    }
}

