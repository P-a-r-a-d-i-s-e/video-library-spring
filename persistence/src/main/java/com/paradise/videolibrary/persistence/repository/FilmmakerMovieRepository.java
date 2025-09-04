package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.entity.Filmmaker;
import com.paradise.videolibrary.persistence.entity.FilmmakerMovie;
import com.paradise.videolibrary.persistence.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FilmmakerMovieRepository extends JpaRepository<FilmmakerMovie, Long> {

    @Query("select f " +
            "from FilmmakerMovie fm " +
            "join fm.filmmaker f " +
            "where fm.movie.id = :movieId")
    List<Filmmaker> findFilmmakersBy(Long movieId);

    @Query("select m " +
            "from FilmmakerMovie fm " +
            "join fm.movie m " +
            "where fm.filmmaker.id = :filmmakerId")
    List<Movie> findMoviesBy(Long filmmakerId);
}
