package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.entity.Filmmaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Optional;

public interface FilmmakerRepository extends JpaRepository<Filmmaker, Long> {

    @Query("select f from Filmmaker f " +
            "where f.firstname like :firstname " +
            "and f.lastname like :lastname " +
            "and f.birthday = :birthday")
    Optional<Filmmaker> findBy(String firstname, String lastname, LocalDate birthday);
}
