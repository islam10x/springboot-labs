package org.horizon.springlab1.service;

import org.horizon.springlab1.model.Book;
import org.horizon.springlab1.repository.BookRepository;
import org.horizon.springlab1.repository.BookRepositoryList;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private BookRepository bookRepository ;
    public BookService(BookRepository bookRepository ) {
        this.bookRepository= bookRepository;


    }
    public void add(Book book) {bookRepository.save(book);}
    public int inventory(String category){
        int res = 0;
        res= bookRepository.countByCategory(category);
        return res;
    }
    public void Update() {for(Book book: bookRepository.findAll()){
        book.setPrice(book.getPrice()*(1.1));
    }
    bookRepository.saveAll(bookRepository.findAll());
    }
    public boolean ExistByIsbn(String isbn){return bookRepository.existsByIsbn(isbn);}
    public boolean ExistByTitle(String title){return bookRepository.existsByTitle(title);}
    public void Delete(String isbn){
        bookRepository.deleteByIsbn(isbn);
    }
    public List<Book> getAll(){
        return bookRepository.findAll();
    }


}
