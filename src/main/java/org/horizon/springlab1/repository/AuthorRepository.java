package org.horizon.springlab1.repository;

import org.horizon.springlab1.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Integer> {

}
