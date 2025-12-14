package org.horizon.springlab1.service;

import org.horizon.springlab1.dto.request.CreateAuthorRequest;
import org.horizon.springlab1.dto.response.AuthorResponse;
import org.horizon.springlab1.model.Author;
import org.horizon.springlab1.model.Book;
import org.horizon.springlab1.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }
    public void addAuthor(CreateAuthorRequest request){
        Author author = new Author();
        author.setName(request.getName());
        author.setEmail(request.getEmail());
        authorRepository.save(author);
    }
    public List<AuthorResponse> getAllAuthors() {
        List<AuthorResponse> responses = new ArrayList<>();

        for (Author author : authorRepository.findAll()) {
            AuthorResponse r = new AuthorResponse();
            r.setId(author.getAuthor_id());
            r.setName(author.getName());
            r.setEmail(author.getEmail());
            responses.add(r);
        }

        return responses;
    }
}
