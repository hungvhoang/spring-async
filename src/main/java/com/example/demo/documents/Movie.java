package com.example.demo.documents;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "movies")
public record Movie(
        @Id
        String id,
        String name,
        String description
) {
}
