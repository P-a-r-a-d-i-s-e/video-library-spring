package com.paradise.videolibrary.core.service;

import com.paradise.videolibrary.api.dto.FilmmakerCreateDto;
import com.paradise.videolibrary.api.dto.FilmmakerReadDto;
import com.paradise.videolibrary.core.mapper.FilmmakerCreateMapper;
import com.paradise.videolibrary.core.mapper.FilmmakerReadMapper;
import com.paradise.videolibrary.persistence.entity.Filmmaker;
import com.paradise.videolibrary.persistence.repository.FilmmakerRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})
class FilmmakerServiceTest {

    private static final Filmmaker FILMMAKER = Filmmaker.builder()
            .id(1L)
            .firstname("Tom")
            .lastname("Cruise")
            .birthday(LocalDate.of(1962, 7, 3))
            .build();

    private static final FilmmakerCreateDto FILMMAKER_CREATE_DTO = FilmmakerCreateDto.builder()
            .firstname("Tom")
            .lastname("Cruise")
            .birthday(LocalDate.of(1962, 7, 3))
            .build();

    private static final FilmmakerReadDto FILMMAKER_READ_DTO = FilmmakerReadDto.builder()
            .id(1L)
            .firstname("Tom")
            .lastname("Cruise")
            .birthday(LocalDate.of(1962, 7, 3))
            .build();

    @Mock
    private FilmmakerRepository filmmakerRepository;

    @Mock
    private FilmmakerCreateMapper filmmakerCreateMapper;

    @Mock
    private FilmmakerReadMapper filmmakerReadMapper;

    @InjectMocks
    private FilmmakerService filmmakerService;

    @Test
    @Disabled
    void create() {
        doReturn(FILMMAKER).when(filmmakerCreateMapper).map(FILMMAKER_CREATE_DTO);
        doReturn(FILMMAKER).when(filmmakerRepository).save(FILMMAKER);
        doReturn(FILMMAKER_READ_DTO).when(filmmakerReadMapper).map(FILMMAKER);

        var actualResult = filmmakerService.create(FILMMAKER_CREATE_DTO);
        assertThat(actualResult).isEqualTo(FILMMAKER_READ_DTO);
    }
}