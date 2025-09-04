package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query("select m From Movie m " +
            "where extract(year from m.release) = :year")
    List<Movie> findMoviesBy(String year);
}
