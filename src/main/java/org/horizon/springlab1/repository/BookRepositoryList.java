package org.horizon.springlab1.repository;

import org.horizon.springlab1.model.Author;
import org.horizon.springlab1.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepositoryList {
    List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(book);
    }
    public Book getBookById(Long id) {
        for (Book book : books) {
            if (Objects.equals(book.getId(), id)) {
                return book;
            }
        }
        return null;
    }
    public boolean searchTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return true;
            }
        }
        return false;
    }
    public Set<Book> SearchCategory(String category) {
        Set<Book> bks = new HashSet<>();
        for (Book book : books) {
            if (book.getCategory().equals(category)) {
                bks.add(book);
            }
        }
        return bks;
    }
    public List<Book> getAll() {
        return books;
    }
    public void UpdatePrices(double changeRate) {
        for (Book book : books) {
            book.setPrice(book.getPrice() + changeRate*book.getPrice());
        }
    }
    public void deleteBookByIsbn(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
    }

    public List<Book> getBooksByPriceRange(double minPrice, double maxPrice) {
        List<Book> theBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getPrice() >= minPrice && book.getPrice() <= maxPrice) {
                theBooks.add(book);
            }
        }
        return theBooks;
    }

    public List<Author> getUniqueAuthors(){
        List<Author> authors = new ArrayList<>();
        for (Book book : books) {
            if(!authors.contains(book.getAuthor())){
                authors.add(book.getAuthor());
            }
        }
        return authors;
    }

}
