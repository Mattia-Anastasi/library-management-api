package it.unisannio.studenti.anastasi.m.library.services;

import it.unisannio.studenti.anastasi.m.library.entities.Author;
import it.unisannio.studenti.anastasi.m.library.entities.Book;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookAuthorManagementService {

    BookService bookService;
    AuthorService authorService;

    public BookAuthorManagementService(BookService bookService, AuthorService authorService){

        this.bookService=bookService;
        this.authorService=authorService;
    }

    /*Associates an author to a specific book
    *
    * @param bookId identifier of the book inside the database
    * @param authorId identifier of the author inside the database
    * @throws NullPointerException if the book or the author cannot be found*/
    @Transactional
    public void assignBookToAuthor(Long bookId, Long authorId) throws NullPointerException{

        Book book=book=bookService.getBook(bookId);
        Author author=authorService.getAuthor(authorId);

        book.addAuthor(author);
        author.addBook(book);

        bookService.addBook(book);
        authorService.addAuthor(author);

    }
}
