package org.horizon.springlab1.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;

import java.util.Set;

@Entity
@Data
@Table(name="tags")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tag_id;
    @Column
    private String name;

    @ManyToMany(mappedBy = "tags")
    private Set<Book> books = new HashSet<>();
}
