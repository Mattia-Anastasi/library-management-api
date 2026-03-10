package it.unisannio.studenti.anastasi.m.library.dtos;

public record BookCopiesDto(
        Long id,
        String isbn,
        Integer availableCopies,
        Integer loanedCopies
) {
}
