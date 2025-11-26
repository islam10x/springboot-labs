package org.horizon.springlab1.controller;

import org.horizon.springlab1.model.Book;
import org.horizon.springlab1.repository.BookRepository;
import org.horizon.springlab1.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    BookRepository bookRepository;
    BookService bookService = new BookService(bookRepository);

    @PostMapping("/saveBook")
    void addBook (@RequestBody Book book) {
        bookService.add(book);
    }
    @GetMapping("/inventory")

    int getAllBooks(@RequestParam String category) {
        return bookService.inventory(category);
    }
    @PutMapping("/updateBooks")
    public void updatePrice () {
        bookService.Update();
    }
    @DeleteMapping("/DeleteBook/{isbn}")
    public void deleteBook (@PathVariable String isbn) {
        bookService.Delete(isbn);
    }

    @GetMapping("/getAll")
    List<Book> getAllBooks() {
        return bookService.getAll();
    }



}
