package org.horizon.springlab1.service;

import org.horizon.springlab1.dto.request.CreateBookRequest;
import org.horizon.springlab1.dto.response.BookResponse;
import org.horizon.springlab1.exception.ResourceNotFoundException;
import org.horizon.springlab1.model.Author;
import org.horizon.springlab1.model.Book;
import org.horizon.springlab1.model.Publisher;
import org.horizon.springlab1.model.Tag;
import org.horizon.springlab1.repository.AuthorRepository;
import org.horizon.springlab1.repository.BookRepository;
import org.horizon.springlab1.repository.PublisherRepository;
import org.horizon.springlab1.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookService {
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;
    private final BookRepository bookRepository;
    private final TagRepository tagRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository,
            PublisherRepository publisherRepository, TagRepository tagRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
        this.tagRepository = tagRepository;
    }

    public void add(CreateBookRequest request) {
        System.out.println("Adding book with data: " + request.toString());
        System.out.println("Author ID: " + request.getAuthorId() + ", Publisher ID: " + request.getPublisherId());

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Author with ID " + request.getAuthorId() + " not found"));

        Publisher publisher = publisherRepository.findById(request.getPublisherId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Publisher with ID " + request.getPublisherId() + " not found"));

        // Convert tag IDs to Tag entities (if any)
        Set<Tag> tags = new HashSet<>();
        if (request.getTagIds() != null && !request.getTagIds().isEmpty()) {
            for (Integer tagId : request.getTagIds()) {
                Tag tag = tagRepository.findById(tagId)
                        .orElseThrow(() -> new ResourceNotFoundException("Tag with ID " + tagId + " not found"));
                tags.add(tag);
            }
        }

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setCategory(request.getCategory());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());
        book.setQuantity(request.getQuantity());
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setTags(tags);

        try {
            Book saved = bookRepository.save(book);
            System.out.println("Book saved successfully with ID: " + saved.getId());
        } catch (Exception e) {
            System.err.println("Error saving book: " + e.getMessage());
            throw new RuntimeException("Failed to save book: " + e.getMessage());
        }
    }

    public int inventory(String category) {
        int res = 0;
        res = bookRepository.countByCategory(category);
        return res;
    }

    public void Update() {
        for (Book book : bookRepository.findAll()) {
            book.setPrice(book.getPrice() * (1.1));
        }
        bookRepository.saveAll(bookRepository.findAll());
    }

    public boolean ExistByIsbn(String isbn) {
        return bookRepository.existsByIsbn(isbn);
    }

    public boolean ExistByTitle(String title) {
        return bookRepository.existsByTitle(title);
    }

    @Transactional
    public void Delete(String isbn) {
        bookRepository.deleteByIsbn(isbn);
    }

    public List<BookResponse> getAll() {
        List<BookResponse> bookResponses = new ArrayList<>();
        for (Book book : bookRepository.findAll()) {
            BookResponse bookResponse = new BookResponse();
            bookResponse.setId(book.getId());
            bookResponse.setTitle(book.getTitle());
            bookResponse.setIsbn(book.getIsbn());
            bookResponse.setPrice(book.getPrice());
            bookResponse.setCategory(book.getCategory());
            bookResponse.setQuantity(book.getQuantity());
            bookResponse.setAuthor(book.getAuthor().getName());
            bookResponse.setPublisher(book.getPublisher().getName());
            bookResponses.add(bookResponse);
        }
        return bookResponses;
    }

    public List<BookResponse> findByCategory(String category) {
        List<BookResponse> bookResponses = new ArrayList<>();
        for (Book book : bookRepository.findByCategory(category)) {
            BookResponse bookResponse = new BookResponse();
            bookResponse.setId(book.getId());
            bookResponse.setTitle(book.getTitle());
            bookResponse.setIsbn(book.getIsbn());
            bookResponse.setPrice(book.getPrice());
            bookResponse.setCategory(book.getCategory());
            bookResponse.setQuantity(book.getQuantity());
            bookResponse.setAuthor(book.getAuthor().getName());
            bookResponse.setPublisher(book.getPublisher().getName());
            bookResponses.add(bookResponse);
        }
        return bookResponses;
    }

}
