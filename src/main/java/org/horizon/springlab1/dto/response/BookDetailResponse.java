package org.horizon.springlab1.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class BookDetailResponse {
    private int id;
    private String title;
    private String isbn;
    private double price;
    private String category;
    private int quantity;

    private AuthorResponse author;
    private PublisherResponse publisher;

    private List<TagResponse> tags;
}
