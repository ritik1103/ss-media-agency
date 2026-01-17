package com.ss.media.repository;

import com.ss.media.model.Enquiry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EnquiryRepository extends MongoRepository<Enquiry, String> {}
