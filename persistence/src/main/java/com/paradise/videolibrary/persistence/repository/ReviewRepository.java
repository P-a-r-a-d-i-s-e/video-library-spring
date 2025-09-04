package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

//    @EntityGraph(attributePaths = {"movie", "user"})
    @Query("select r From Review r " +
            "join r.movie m " +
            "where m.id = :movieId")
    List<Review> findReviewsForMovieBy(Long movieId);

//    @EntityGraph(attributePaths = {"movie", "user"})
    @Query("select r From Review r " +
            "join r.user u " +
            "where u.id = :userId")
    List<Review> findReviewsForUserBy(Long userId);
}
