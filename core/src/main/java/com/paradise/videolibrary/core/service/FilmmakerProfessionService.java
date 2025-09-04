package com.paradise.videolibrary.core.service;

import com.paradise.videolibrary.core.dto.FilmmakerProfessionCreateDto;
import com.paradise.videolibrary.core.dto.FilmmakerProfessionReadDto;
import com.paradise.videolibrary.core.mapper.FilmmakerProfessionCreateMapper;
import com.paradise.videolibrary.core.mapper.FilmmakerProfessionReadMapper;
import com.paradise.videolibrary.persistence.repository.FilmmakerProfessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class FilmmakerProfessionService {

    private final FilmmakerProfessionRepository filmmakerProfessionRepository;
    private final FilmmakerProfessionCreateMapper filmmakerProfessionCreateMapper;
    private final FilmmakerProfessionReadMapper filmmakerProfessionReadMapper;

    @Transactional
    public FilmmakerProfessionReadDto create(FilmmakerProfessionCreateDto dto) {
        return Optional.of(dto)
                .map(filmmakerProfessionCreateMapper::map)
                .map(filmmakerProfessionRepository::save)
                .map(filmmakerProfessionReadMapper::map)
                .orElseThrow();
    }
}
