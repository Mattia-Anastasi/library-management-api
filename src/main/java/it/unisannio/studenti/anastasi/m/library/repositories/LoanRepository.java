package it.unisannio.studenti.anastasi.m.library.repositories;

import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.entities.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> getLoansByBook(Book book);
}
