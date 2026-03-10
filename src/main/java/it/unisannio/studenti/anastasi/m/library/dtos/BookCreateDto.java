package it.unisannio.studenti.anastasi.m.library.dtos;

import it.unisannio.studenti.anastasi.m.library.utils.Genre;

public record BookCreateDto(
        String isbn,
        String title,
        Genre genre,
        Integer availableCopies
) {
}
