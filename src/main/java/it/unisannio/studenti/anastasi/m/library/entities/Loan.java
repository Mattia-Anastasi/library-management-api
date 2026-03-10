package it.unisannio.studenti.anastasi.m.library.entities;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fiscalCode;

    @ManyToOne
    private Book book;

    @Column
    @PastOrPresent
    @NotNull
    private LocalDate start;

    @Column
    @FutureOrPresent
    @NotNull
    private LocalDate end;

    @Column
    private LocalDate returnDate;

    public Loan() {}
    public Long getId() {
        return id;
    }

    public Loan(String fiscalCode, Book book, LocalDate start, LocalDate end) {
        this.fiscalCode = fiscalCode;
        this.book = book;
        this.start = start;
        this.end = end;
    }

    public String getFiscalCode() {
        return fiscalCode;
    }

    public void setFiscalCode(String fiscalCode) {
        this.fiscalCode = fiscalCode;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
