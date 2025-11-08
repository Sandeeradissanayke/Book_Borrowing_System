package edu.icet.com.model.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Book {


    private Long id;

    private String title;

    private String author;

    private String publisher;

    private String isbn;

    private String category;

    private int availableCopies;
}
