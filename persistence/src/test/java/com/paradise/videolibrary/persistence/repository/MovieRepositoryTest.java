package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.TestBase;
import com.paradise.videolibrary.persistence.entity.Movie;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor
class MovieRepositoryTest extends TestBase {

    private static final Movie MOVIE1 = Movie.builder()
        .id(2L)
        .title("Love in Paris")
        .release(LocalDate.parse("2002-05-20"))
        .country("France")
        .genre("Romance")
        .build();

    private static final Movie MOVIE2 = Movie.builder()
            .id(3L)
            .title("Space Odyssey")
            .release(LocalDate.parse("2002-07-10"))
            .country("UK")
            .genre("Sci-Fi")
            .build();

    private final MovieRepository movieRepository;

    @Test
    void findMovies() {
        List<Movie> movies = movieRepository.findMoviesBy("2002");

        assertThat(movies).hasSize(2);
        assertThat(movies.getFirst()).isEqualTo(MOVIE1);
        assertThat(movies.get(1)).isEqualTo(MOVIE2);
    }
}