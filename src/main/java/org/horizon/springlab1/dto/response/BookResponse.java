package org.horizon.springlab1.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class BookResponse {
    private int id;
    private String title;
    private String isbn;
    private double price;
    private String category;
    private int quantity;

    private String author;
    private String publisher;
    private List<String> tags;
}

