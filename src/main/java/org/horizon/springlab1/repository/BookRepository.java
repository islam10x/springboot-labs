package org.horizon.springlab1.repository;

import org.horizon.springlab1.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByTitle(String title);

    boolean existsByIsbn(String isbn);

    void deleteByIsbn(String isbn);

    int countByCategory(String Category);

    List<Book> findByCategory(String Category);

}
