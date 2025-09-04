package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.TestBase;
import com.paradise.videolibrary.persistence.entity.Filmmaker;
import com.paradise.videolibrary.persistence.entity.Movie;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor
class FilmmakerMovieRepositoryTest extends TestBase {

    private static final Long MOVIE_ID = 1L;
    private static final Filmmaker JOHN_SMITH = Filmmaker.builder()
            .id(1L)
            .firstname("John")
            .lastname("Smith")
            .birthday(LocalDate.parse("1970-01-01"))
            .build();

    private static final Filmmaker ANNA_JONSON = Filmmaker.builder()
            .id(2L)
            .firstname("Anna")
            .lastname("Johnson")
            .birthday(LocalDate.parse("1980-02-02"))
            .build();

    private static final Movie MOVIE = Movie.builder()
            .id(1L)
            .title("The First Adventure")
            .release(LocalDate.parse("2001-01-15"))
            .country("USA")
            .genre("Adventure")
            .build();

    private final FilmmakerMovieRepository filmmakerMovieRepository;

    @Test
    void findFilmmakers() {
        List<Filmmaker> filmmakers = filmmakerMovieRepository.findFilmmakersBy(MOVIE_ID);

        assertThat(filmmakers).hasSize(2);
        assertThat(filmmakers.getFirst()).isEqualTo(JOHN_SMITH);
        assertThat(filmmakers.get(1)).isEqualTo(ANNA_JONSON);
    }

    @Test
    void findMovies() {
        List<Movie> movies = filmmakerMovieRepository.findMoviesBy(JOHN_SMITH.getId());

        assertThat(movies).hasSize(1);
        assertThat(movies.getFirst()).isEqualTo(MOVIE);
    }
}
