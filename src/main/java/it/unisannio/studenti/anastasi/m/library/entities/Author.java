package it.unisannio.studenti.anastasi.m.library.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

import java.util.List;

@Entity
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    @Length(max=100)
    private String fullName;

    @ManyToMany
    @JsonBackReference
    private List<Book> books;

    public Long getId() {
        return id;
    }
    
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void removeBook(Long bookId){

        for(Book book:books)
            if(book.getId().equals(bookId))
                books.remove(book);
    }

    public void addBook(Book book){

        books.add(book);
    }
}
