package it.unisannio.studenti.anastasi.m.library.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import it.unisannio.studenti.anastasi.m.library.utils.Genre;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.validator.constraints.UniqueElements;

import java.util.List;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    @NotBlank
    private String isbn;

    @Column
    @NotBlank
    private String title;

    @Column
    @NotNull
    private Genre genre;

    @Column
    @ColumnDefault(value="1")
    @PositiveOrZero
    private Integer availableCopies=1;

    @Column
    @ColumnDefault(value="0")
    @PositiveOrZero
    private Integer loanedCopies=0;

    @ManyToMany(mappedBy="books")
    @UniqueElements
    @JsonManagedReference
    private List<Author> authors;

    public Book() {
    }

    public Long getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(Integer availableCopies) {
        this.availableCopies = availableCopies;
    }

    public Integer getLoanedCopies() {
        return loanedCopies;
    }

    public void setLoanedCopies(Integer loanedCopies) {
        this.loanedCopies = loanedCopies;
    }

    public List<Author> getAuthors(){
        return authors;
    }

    public void removeAuthor(Long authorId){

        for(Author author:authors)
            if(author.getId().equals(authorId))
                authors.remove(author);

    }

    public void addAuthor(Author author){

        authors.add(author);
    }
}
