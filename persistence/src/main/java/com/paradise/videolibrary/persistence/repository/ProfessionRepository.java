package com.paradise.videolibrary.persistence.repository;

import com.paradise.videolibrary.persistence.entity.Profession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfessionRepository extends JpaRepository<Profession, Integer> {

    Optional<Profession> findByProfession(String profession);
}
