package org.horizon.springlab1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="publisher")
@Data
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer publisher_id;
    @Column
    private String name;
    @Column
    private String address;
    @OneToMany(mappedBy ="publisher")
    private List<Book> books;
}
