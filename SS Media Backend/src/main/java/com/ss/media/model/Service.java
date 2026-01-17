package com.ss.media.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "services")
public class Service {
    @Id
    private String id;
    private String title;
    private String description;
    private String iconName;
    private List<String> features;
    private Double price;
}

