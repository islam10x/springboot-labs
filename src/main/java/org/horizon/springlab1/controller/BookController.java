package org.horizon.springlab1.controller;

import org.horizon.springlab1.dto.request.CreateAuthorRequest;
import org.horizon.springlab1.dto.request.CreateBookRequest;
import org.horizon.springlab1.dto.request.CreatePublisherRequest;
import org.horizon.springlab1.dto.request.CreateTagRequest;
import org.horizon.springlab1.dto.response.AuthorResponse;
import org.horizon.springlab1.dto.response.BookResponse;
import org.horizon.springlab1.dto.response.PublisherResponse;
import org.horizon.springlab1.dto.response.TagResponse;
import org.horizon.springlab1.service.AuthorService;
import org.horizon.springlab1.service.BookService;
import org.horizon.springlab1.service.PublisherService;
import org.horizon.springlab1.service.TagService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {
    AuthorService authorService;
    BookService bookService;
    PublisherService publisherService;
    TagService tagService;

    public BookController(AuthorService authorService,BookService bookService,PublisherService publisherService,TagService tagService) {
        this.authorService = authorService;
        this.bookService = bookService;
        this.publisherService = publisherService;
        this.tagService = tagService;

    }

    @PostMapping("/saveBook")
    void addBook (@RequestBody CreateBookRequest request) {
        try {
            bookService.add(request);
        } catch (Exception e) {
            System.err.println("Error in addBook: " + e.getMessage());
            throw e; // Re-throw to let Spring handle the response
        }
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
    List<BookResponse> getAllBooks() {
        return bookService.getAll();
    }
    @PostMapping("/addAuthor")
    void addAuthor(@RequestBody CreateAuthorRequest author) {
        authorService.addAuthor(author);
    }

    @GetMapping("/filter")
    List<BookResponse> findByCategory(@RequestParam String category) {
        return bookService.findByCategory(category);
    }
    @PostMapping("/addPublisher")
    void addPublisher(@RequestBody CreatePublisherRequest publisher) {publisherService.addPublisher(publisher);}
    @PostMapping("/addTag")
    void addTag(@RequestBody CreateTagRequest tag) {tagService.addTag(tag);}
    
    @GetMapping("/exists/isbn/{isbn}")
    boolean existsByIsbn(@PathVariable String isbn) {
        return bookService.ExistByIsbn(isbn);
    }

    @GetMapping("/exists/title/{title}")
    boolean existsByTitle(@PathVariable String title) {
        return bookService.ExistByTitle(title);
    }

    @GetMapping("/authors")
    List<AuthorResponse> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @GetMapping("/publishers")
    List<PublisherResponse> getAllPublishers() {
        return publisherService.getAllPublishers();
    }

    @GetMapping("/tags")
    List<TagResponse> getAllTags() {
        return tagService.getAllTags();
    }

}
