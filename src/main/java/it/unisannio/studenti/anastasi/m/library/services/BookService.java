package it.unisannio.studenti.anastasi.m.library.services;

import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.repositories.BookRepository;
import it.unisannio.studenti.anastasi.m.library.utils.Genre;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private BookRepository repository;

    public BookService(BookRepository repository){ this.repository=repository;}

    public List<Book> getCatalogue(){

        return repository.findAll();
    }

    public Book addBook(Book book){

        return repository.save(book);
    }

    public Book getBook(Long id){
        return  repository.findById(id).orElse(null);
    }

    public Book getBook(String isbn){
        return repository.findByIsbn(isbn).orElse(null);
    }

    public List<Book> getBooksByGenre(Genre genre){

        return repository.findByGenre(genre);
    }

    public List<Book> getBooksByTitle(String title){

        return repository.findByTitle(title);
    }

    @Transactional
    public boolean setBookAvailableCopies(Long id,Integer number){

        Optional<Book> op=repository.findById(id);
        if(op.isPresent()) {
            Book book=op.get();
            book.setAvailableCopies(number);
            repository.save(book);
            return true;
        }

        return false;
    }

    /*Updates book fields to register a loan, if possible
    *
    * @param isbn ISBN code of the book
    * @throws NullPointerException if the book cannot be found
    * @return true if the book has been updated, false otherwise*/
    @Transactional
    public boolean loanBook(String isbn) throws NullPointerException{

        Book book=getBook(isbn);
        int availableCopies, loanedCopies;
        if( (availableCopies=book.getAvailableCopies())>0) {
            loanedCopies = book.getLoanedCopies();
            book.setAvailableCopies(availableCopies - 1);
            book.setLoanedCopies(loanedCopies + 1);
            repository.save(book);
            return true;
        }
        return false;
    }

    /*Updates book fields to register the return of loaned book copy, if possible
     *
     * @param id identifier of the book
     * @return true if the book has been updated, false otherwise*/
    @Transactional
    public boolean returnLoanedBook(Long id){

        Book book=getBook(id);
        int availableCopies, loanedCopies;
        if(book!=null && (availableCopies=book.getLoanedCopies())>0) {
            loanedCopies = book.getLoanedCopies();
            book.setAvailableCopies(availableCopies +1);
            book.setLoanedCopies(loanedCopies - 1);
            repository.save(book);
            return true;
        }
        return false;
    }

}
