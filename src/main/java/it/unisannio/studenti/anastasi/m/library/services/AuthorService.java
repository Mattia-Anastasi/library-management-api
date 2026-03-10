package it.unisannio.studenti.anastasi.m.library.services;

import it.unisannio.studenti.anastasi.m.library.entities.Author;
import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.repositories.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private AuthorRepository repository;

    public AuthorService (AuthorRepository repository){

        this.repository=repository;
    }

    public Author addAuthor(Author author){

        return repository.save(author);
    }

    public Author getAuthor(Long id){
        return  repository.findById(id).orElse(null);
    }

    public List<Author> getAuthors(){

        return repository.findAll();
    }

    public List<Author> getAuthorByFullName(String fullName) {

        return repository.findAuthorsByFullName(fullName);
    }

}
