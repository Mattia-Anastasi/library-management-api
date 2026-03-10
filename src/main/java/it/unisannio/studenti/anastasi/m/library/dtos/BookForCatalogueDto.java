package it.unisannio.studenti.anastasi.m.library.dtos;

import it.unisannio.studenti.anastasi.m.library.utils.Genre;

import java.util.List;

public record BookForCatalogueDto(
        String isbn,
        String title,
        Genre genre,
        List<AuthorDto> authors
) {
}
