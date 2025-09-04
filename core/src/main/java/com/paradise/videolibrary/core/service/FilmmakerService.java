package com.paradise.videolibrary.core.service;

import com.paradise.videolibrary.api.dto.FilmmakerCreateDto;
import com.paradise.videolibrary.api.dto.FilmmakerReadDto;
import com.paradise.videolibrary.core.dto.FilmmakerProfessionCreateDto;
import com.paradise.videolibrary.core.mapper.FilmmakerCreateMapper;
import com.paradise.videolibrary.core.mapper.FilmmakerReadMapper;
import com.paradise.videolibrary.persistence.repository.FilmmakerRepository;
import com.paradise.videolibrary.persistence.repository.ProfessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class FilmmakerService {

    private final FilmmakerRepository filmmakerRepository;
    private final ProfessionRepository professionRepository;

    private final FilmmakerReadMapper filmmakerReadMapper;
    private final FilmmakerCreateMapper filmmakerCreateMapper;

    private final FilmmakerProfessionService filmmakerProfessionService;

    @Transactional
    public FilmmakerReadDto create(FilmmakerCreateDto filmmakerDto) {
        return Optional.of(filmmakerDto)
                .map(dto -> {
                    var filmmaker = filmmakerCreateMapper.map(dto);
                    var profession = professionRepository.findByProfession(dto.getProfession());
                    var filmmakerProfessionCreateDto = FilmmakerProfessionCreateDto.builder()
                            .filmmaker(filmmaker)
                            .profession(profession.orElseThrow())
                            .build();
                    filmmakerProfessionService.create(filmmakerProfessionCreateDto);
                    return filmmaker;
                })
                .map(filmmakerRepository::save)
                .map(filmmakerReadMapper::map)
                .orElseThrow();
    }
}
