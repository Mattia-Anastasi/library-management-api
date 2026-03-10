package it.unisannio.studenti.anastasi.m.library.repositories;

import it.unisannio.studenti.anastasi.m.library.entities.Book;
import it.unisannio.studenti.anastasi.m.library.utils.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    List<Book> findByGenre(Genre genre);
    List<Book> findByTitle(String title);
}
