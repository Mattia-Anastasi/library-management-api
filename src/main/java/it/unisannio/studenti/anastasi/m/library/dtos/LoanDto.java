package it.unisannio.studenti.anastasi.m.library.dtos;

import java.time.LocalDate;

public record LoanDto(
        Long id,
        String fiscalCode,
        String isbn,
        String bookTitle,
        LocalDate start,
        LocalDate dueDate,
        LocalDate returnDate
) {
}
