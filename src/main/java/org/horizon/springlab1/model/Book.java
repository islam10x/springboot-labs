package org.horizon.springlab1.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;

@Data
@Entity
@Table(name = "books")
public class Book {
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @NotBlank(message = "Title cannot be blank") private String title;
    @Column
    @NotBlank(message ="author cannot be null") private String author;
    @Column(unique=true)
    @NotBlank(message ="isbn cannot be null") @Pattern(regexp = "^\\d{2}-\\d{3}-\\d{3}$", message = "ISBN must be in the format xx-xxx-xxx") private String isbn;
    @Column
    @Min(value = 0, message = "Price must be greater than 0") private double price;
    @Column
    private String category;
    @Column
    @Min(value = 0, message = "quantity must be greater than 0") private int quantity;

    public String getTitle() {
        return title;
    }

    public @NotBlank(message = "author cannot be null") String getAuthor() {
        return author;
    }

    public @NotBlank(message = "isbn cannot be null") @Pattern(regexp = "^\\d{2}-\\d{3}-\\d{3}$", message = "ISBN must be in the format xx-xxx-xxx") String getIsbn() {
        return isbn;
    }

    @Min(value = 0, message = "Price must be greater than 0")
    public double getPrice() {
        return price;
    }

    @Min(value = 0, message = "quantity must be greater than 0")
    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }
    public Long getId() {
        return id;
    }

    public void setId(@NotNull(message = "ID cannot be null") Long id) {
        this.id = id;
    }

    public void setTitle(@NotBlank(message = "Title cannot be blank") String title) {
        this.title = title;
    }

    public void setAuthor(@NotBlank(message = "author cannot be null") String author) {
        this.author = author;
    }

    public void setPrice(@Min(value = 0, message = "Price must be greater than 0") double price) {
        this.price = price;
    }

    public void setIsbn(@NotBlank(message = "isbn cannot be null") @Pattern(regexp = "^\\d{2}-\\d{3}-\\d{3}$", message = "ISBN must be in the format xx-xxx-xxx") String isbn) {
        this.isbn = isbn;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(@Min(value = 0, message = "quantity must be greater than 0") int quantity) {
        this.quantity = quantity;
    }
}
