package it.unisannio.studenti.anastasi.m.library.utils;

import it.unisannio.studenti.anastasi.m.library.dtos.*;
import it.unisannio.studenti.anastasi.m.library.entities.Author;
import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.entities.Loan;
import java.util.List;

public class DtoMapper {

    public static AuthorDto toAuthorDto(Author author){

        return new AuthorDto(author.getId(), author.getFullName());
    }

    public static BookForCatalogueDto toBookForCatalogueDto(Book book){

        List<AuthorDto> listDto=book.getAuthors().stream().map(DtoMapper::toAuthorDto).toList();
        return new BookForCatalogueDto(book.getIsbn(), book.getTitle(), book.getGenre(), listDto);
    }

    public static BookCopiesDto toBookCopiesDto(Book book){

        return new BookCopiesDto(book.getId(), book.getIsbn(), book.getAvailableCopies(), book.getLoanedCopies());
    }

    public static LoanDto toLoanDto(Loan loan){

        return new LoanDto(loan.getId(), loan.getFiscalCode(), loan.getBook().getIsbn(), loan.getBook().getTitle(),
                loan.getStart(), loan.getEnd(), loan.getReturnDate());
    }

    public static BookIdIsbnDto toBookIdIsbnDto(Book book){

        return new BookIdIsbnDto(book.getId(), book.getIsbn());
    }

    public static Author toAuthor(AuthorDto dto){

        Author author=new Author();
        author.setFullName(dto.fullName());
        return author;
    }

    public static Book toBook(BookCreateDto dto){

        Book book=new Book();
        book.setIsbn(dto.isbn());
        book.setTitle(dto.title());
        book.setGenre(dto.genre());
        book.setAvailableCopies(dto.availableCopies()!=null ? dto.availableCopies() : 1);
        return book;
    }
}
