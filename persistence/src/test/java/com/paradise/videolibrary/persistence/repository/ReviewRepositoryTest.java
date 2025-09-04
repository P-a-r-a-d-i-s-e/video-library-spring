package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.TestBase;
import com.paradise.videolibrary.persistence.entity.Movie;
import com.paradise.videolibrary.persistence.entity.Review;
import com.paradise.videolibrary.persistence.entity.Role;
import com.paradise.videolibrary.persistence.entity.User;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor
class ReviewRepositoryTest extends TestBase {

    private static final Movie MOVIE = Movie.builder()
            .id(20L)
            .title("Silver Lining")
            .release(LocalDate.parse("2020-06-06"))
            .country("Japan")
            .genre("Romance")
            .build();
    private static final User USER1 = User.builder()
            .id(9L)
            .firstname("Ivy")
            .lastname("Lee")
            .email("ivy.lee@example.com")
            .password("pass9")
            .role(Role.USER)
            .build();
    private static final User USER2 = User.builder()
            .id(10L)
            .firstname("Jack")
            .lastname("Walker")
            .email("jack.walker@example.com")
            .password("pass10")
            .role(Role.USER)
            .build();
    private static final Review REVIEW1 = Review.builder()
            .id(39L)
            .movie(MOVIE)
            .user(USER1)
            .content("Romantic.")
            .grade(7)
            .build();
    private static final Review REVIEW2 = Review.builder()
            .id(40L)
            .movie(MOVIE)
            .user(USER2)
            .content("Sweet story.")
            .grade(8)
            .build();

    private final ReviewRepository reviewRepository;

    @Test
    void findReviewsForMovie() {
        List<Review> reviews = reviewRepository.findReviewsForMovieBy(MOVIE.getId());

        assertThat(reviews).hasSize(2);
        assertThat(reviews.getFirst()).isEqualTo(REVIEW1);
        assertThat(reviews.get(1)).isEqualTo(REVIEW2);
    }

    @Test
    void findReviewsForUser() {
        List<Review> reviews = reviewRepository.findReviewsForUserBy(USER1.getId());

        assertThat(reviews).hasSize(2);
        assertThat(reviews.getFirst().getUser().getId()).isEqualTo(USER1.getId());
        assertThat(reviews.get(1).getUser().getId()).isEqualTo(USER1.getId());
    }
}
