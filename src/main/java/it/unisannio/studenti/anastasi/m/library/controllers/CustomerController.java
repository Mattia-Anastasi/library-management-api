package it.unisannio.studenti.anastasi.m.library.controllers;


import it.unisannio.studenti.anastasi.m.library.dtos.AuthorDto;
import it.unisannio.studenti.anastasi.m.library.dtos.BookForCatalogueDto;
import it.unisannio.studenti.anastasi.m.library.dtos.LoanDto;
import it.unisannio.studenti.anastasi.m.library.entities.Author;
import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.entities.Loan;
import it.unisannio.studenti.anastasi.m.library.services.AuthorService;
import it.unisannio.studenti.anastasi.m.library.services.BookService;
import it.unisannio.studenti.anastasi.m.library.services.LoanService;
import it.unisannio.studenti.anastasi.m.library.utils.DtoMapper;
import it.unisannio.studenti.anastasi.m.library.utils.Genre;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("library/api/customer")
public class CustomerController {

    public final BookService bookService;
    public final AuthorService authorService;
    public final LoanService loanService;

    public CustomerController(BookService bookService, AuthorService authorService, LoanService loanService){
        this.bookService = bookService;
        this.authorService = authorService;
        this.loanService = loanService;
    }


    //Endpoints to manipulate authors


    @GetMapping("/books/catalogue")
    public List<BookForCatalogueDto> getCatalogue(){

        return  bookService.getCatalogue().stream().map(DtoMapper::toBookForCatalogueDto).toList();
    }

    @GetMapping("/books/{isbn}")
    public ResponseEntity<BookForCatalogueDto> getBook(@PathVariable String isbn){

        Book book=bookService.getBook(isbn);
       if(book==null)
           return ResponseEntity.notFound().build();
       return ResponseEntity.ok(DtoMapper.toBookForCatalogueDto(book));
    }

    @GetMapping("/books/catalogue/genre")
    public List<BookForCatalogueDto> getBooksByGenre(@RequestParam Genre genre){

        return bookService.getBooksByGenre(genre).stream().map(DtoMapper::toBookForCatalogueDto).toList();
    }

    @GetMapping("/books/catalogue/title")
    public List<BookForCatalogueDto> getBooksByTitle(@RequestParam String title){

        return bookService.getBooksByTitle(title).stream().map(DtoMapper::toBookForCatalogueDto).toList();
    }

    @GetMapping("/books/catalogue/Author-id")
    public List<BookForCatalogueDto> getBooksByTitle(@RequestParam Long id){

        return authorService.getAuthor(id).getBooks().stream().map(DtoMapper::toBookForCatalogueDto).toList();
    }


    //Endpoints to manipulate authors


    @GetMapping("/authors/{id}")
    public ResponseEntity<Author> getAuthor(@PathVariable Long id){

        Author author=authorService.getAuthor(id);
        if(author==null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(author);
    }

    @GetMapping("/authors/search")
    public ResponseEntity<List<AuthorDto>> getAuthor(@RequestParam("fullName")String fullName){

        List<Author> list=authorService.getAuthorByFullName(fullName);
        if(list.isEmpty())
            return ResponseEntity.notFound().build();
        List<AuthorDto> listDto=list.stream().map(DtoMapper::toAuthorDto).toList();
        return ResponseEntity.ok(listDto);
    }

    @GetMapping("/authors")
    public List<AuthorDto> getAuthors(){

        return authorService.getAuthors().stream().map(DtoMapper::toAuthorDto).toList();
    }

    //Endpoints to manipulate loans

    @PostMapping("/books/{isbn}/loan")
    public ResponseEntity<LoanDto> requestLoan(@PathVariable String isbn,
                                           @RequestParam(name="fiscalCode") String fiscalCode){
        Loan loan;
        try {
            if ((loan = loanService.newLoan(isbn, fiscalCode)) != null)
                return ResponseEntity.ok(DtoMapper.toLoanDto(loan));
        }catch(NullPointerException e){ return ResponseEntity.notFound().build();}
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}
