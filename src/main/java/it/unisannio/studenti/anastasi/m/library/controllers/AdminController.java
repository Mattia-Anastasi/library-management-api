package it.unisannio.studenti.anastasi.m.library.controllers;

import it.unisannio.studenti.anastasi.m.library.dtos.*;
import it.unisannio.studenti.anastasi.m.library.entities.Author;
import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.entities.Loan;
import it.unisannio.studenti.anastasi.m.library.services.BookAuthorManagementService;
import it.unisannio.studenti.anastasi.m.library.services.BookService;
import it.unisannio.studenti.anastasi.m.library.services.AuthorService;
import it.unisannio.studenti.anastasi.m.library.services.LoanService;
import it.unisannio.studenti.anastasi.m.library.utils.DtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("library/api/admin")
public class AdminController {

    BookService bookService;
    AuthorService authorService;
    BookAuthorManagementService bookAuthorManagementService;
    LoanService loanService;

    AdminController(BookAuthorManagementService bookAuthorManagementService, BookService bookService,
                    AuthorService authorService, LoanService loanService){
        this.bookService=bookService;
        this.authorService=authorService;
        this.bookAuthorManagementService = bookAuthorManagementService;
        this.loanService = loanService;
    }

    @GetMapping("/books/{id}")
    public Book getBook(@PathVariable Long id){

        return bookService.getBook(id);
    }

    @GetMapping("/books")
    public List<BookIdIsbnDto> getBookIdIsbnList(){

        return bookService.getCatalogue().stream().map(DtoMapper::toBookIdIsbnDto).toList();
    }

    @PostMapping("/books")
    @Valid
    public ResponseEntity<Book> addBook(@RequestBody BookCreateDto bookDto) {


        return ResponseEntity.ok(bookService.addBook(DtoMapper.toBook(bookDto)));

    }

    @PutMapping("books/{id}/authors")
    @Valid
    public ResponseEntity assignBookToAuthor(@PathVariable(name = "id") Long bookId, @RequestParam("author-id") Long authorId) {

        try {
            bookAuthorManagementService.assignBookToAuthor(bookId, authorId);
        } catch (NullPointerException e) {

            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.accepted().build();
    }

    @PutMapping("books/{id}/available-copies")
    @Valid
    public ResponseEntity setBookAvailableCopies(@PathVariable Long id,
                                                     @RequestParam(name = "number") Integer number){

        if(bookService.setBookAvailableCopies(id,number))
            return ResponseEntity.ok().build();
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("books/{id}/copies")
    public ResponseEntity<BookCopiesDto> getBookAvailableCopies(@PathVariable() Long id){

        Book book=bookService.getBook(id);
        if(book!=null)
            return ResponseEntity.ok(DtoMapper.toBookCopiesDto(book));
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/authors")
    @Valid
    public Author addAuthor(@RequestBody AuthorDto authorDto){

        return authorService.addAuthor(DtoMapper.toAuthor(authorDto));
    }

    @GetMapping("/loans")
    public List<LoanDto> getLoans(){

        return loanService.getLoans().stream().map(DtoMapper::toLoanDto).toList();
    }

    @GetMapping("/books/{book-id}/loans")
    public List<LoanDto> getLoans(@PathVariable(name="book-id") Long id){

        return loanService.getLoansByBookId(id).stream().map(DtoMapper::toLoanDto).toList();
    }

    @GetMapping("loans/{id}")
    public ResponseEntity<LoanDto> getLoan(@PathVariable Long id){

        Loan loan;
        try{
            loan=loanService.getLoan(id);
        }catch(NoSuchElementException e){return ResponseEntity.notFound().build();}
        return ResponseEntity.ok(DtoMapper.toLoanDto(loan));
    }

    @PutMapping("/loans/{id}")
    public ResponseEntity<LoanDto> extinguishLoan(@PathVariable Long id ){
        Loan loan;
        try{
            loan=loanService.extinguishLoan(id);
        }catch (NullPointerException e){return ResponseEntity.notFound().build();}
        return ResponseEntity.ok(DtoMapper.toLoanDto(loan));
    }
}
