package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.TestBase;
import com.paradise.videolibrary.persistence.entity.Filmmaker;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.util.Optional;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor
class FilmmakerRepositoryTest extends TestBase {

    private static final Filmmaker ROBERT = Filmmaker.builder()
            .id(3L)
            .firstname("Robert")
            .lastname("Brown")
            .birthday(LocalDate.parse("1965-03-03"))
            .build();

    private static final Filmmaker MICHAEL = Filmmaker.builder()
            .id(5L)
            .firstname("Michael")
            .lastname("Miller")
            .birthday(LocalDate.parse("1975-05-05"))
            .build();

    private final FilmmakerRepository filmmakerRepository;

    @ParameterizedTest
    @MethodSource("com.paradise.videolibrary.persistence.repository.FilmmakerRepositoryTest#getArgumentsForFindByParameterizedTest")
    void findByParameterizedTest(String firstname, String lastname, LocalDate birthDay, Optional<Filmmaker> filmmaker) {
        var maybeFilmmaker = filmmakerRepository.findBy(firstname, lastname, birthDay);
        assertThat(maybeFilmmaker).isEqualTo(filmmaker);
    }

    static Stream<Arguments> getArgumentsForFindByParameterizedTest() {
        return Stream.of(
                Arguments.of("Robert", "Brown", LocalDate.parse("1965-03-03"), Optional.of(ROBERT)),
                Arguments.of("Michael", "Miller", LocalDate.parse("1975-05-05"), Optional.of(MICHAEL)),
                Arguments.of("Michaeld", "Miller", LocalDate.parse("1975-05-05"), Optional.empty()),
                Arguments.of("Michael", "Mill", LocalDate.parse("1975-05-05"), Optional.empty()),
                Arguments.of("Michael", "Miller", LocalDate.parse("1995-05-05"), Optional.empty()),
                Arguments.of("", "", LocalDate.now(), Optional.empty()),
                Arguments.of("dummy", "dummy", LocalDate.now(), Optional.empty())
        );
    }
}
