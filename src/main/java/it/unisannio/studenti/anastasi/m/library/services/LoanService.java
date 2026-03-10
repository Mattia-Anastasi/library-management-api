package it.unisannio.studenti.anastasi.m.library.services;
import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.entities.Loan;
import it.unisannio.studenti.anastasi.m.library.repositories.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class LoanService {

    BookService bookService;
    LoanRepository repository;

    public LoanService (BookService bookService, LoanRepository repository){
        this.bookService=bookService;
        this.repository=repository;
    }

    public List<Loan> getLoans(){

        return repository.findAll();
    }

    public List<Loan> getLoansByBookId(Long id){

        return getLoansByBook(bookService.getBook(id));
    }

    public List<Loan> getLoansByBook(Book book){

        return repository.getLoansByBook(book);
    }

    public Loan getLoan(Long id) throws NoSuchElementException {

        return repository.findById(id).get();
    }

    /*Register the loan of a book copy, if available
    *
    * @param isbn ISBN code of the book
    * @param fiscalCode Fiscal code of the client
    * @return Loan object if the loan is possible, null otherwise*/
    @Transactional
    public Loan newLoan(String isbn, String fiscalCode){

        if (bookService.loanBook(isbn)) {

            Book book = bookService.getBook(isbn);
            Loan loan = new Loan(fiscalCode, book, LocalDate.now(),
                    LocalDate.now().plusDays(14));
            repository.save(loan);
            return loan;
        }

        return null;
    }

    /*Extinguishes the loan of a book copy
     *
     * @param loanId identifier of the loan
     * @throws NullPointerException if the loan cannot be found with the loanId
     * @return the same Loan object with the return data updated*/
    @Transactional
    public Loan extinguishLoan(Long loanId) throws NullPointerException{
        Optional<Loan> op=repository.findById(loanId);
        op.get().setReturnDate(LocalDate.now());
        bookService.returnLoanedBook(op.get().getBook().getId());
        repository.save(op.get());
        return op.get();
    }
}
