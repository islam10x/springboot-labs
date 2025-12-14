package org.horizon.springlab1.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @ManyToOne
    @JoinColumn(name="author_id")
    private Author author;

    @Column(unique=true)
    private String isbn;

    @Min(value = 0, message = "Price must be greater than 0")
    private double price;

    private String category;

    @Min(value = 0, message = "quantity must be greater than 0")
    private int quantity;

    @ManyToOne
    @JoinColumn(name="publisher_id")
    private Publisher publisher;
    @ManyToMany
    @JoinTable(
            name = "book_tag",
            joinColumns = @JoinColumn(name = "id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private Set<Tag> tags = new HashSet<>();
}

