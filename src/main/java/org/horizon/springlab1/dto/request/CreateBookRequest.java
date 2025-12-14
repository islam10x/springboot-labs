package org.horizon.springlab1.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Set;


@Data
public class CreateBookRequest {

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotNull(message = "Author ID is required")
    private int authorId;

    @NotNull(message = "Publisher ID is required")
    private int publisherId;

    @NotBlank(message = "ISBN cannot be null")
    @Pattern(regexp = "^\\d{2}-\\d{3}-\\d{3}$", message = "ISBN must be in the format xx-xxx-xxx")
    private String isbn;

    @Min(value = 0, message = "Price must be greater than or equal to 0")
    private double price;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    @Min(value = 0, message = "Quantity must be greater than or equal to 0")
    private int quantity;

    private Set<Integer> tagIds;
    // Getters and setters
}

