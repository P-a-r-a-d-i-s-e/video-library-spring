package com.paradise.videolibrary.core.mapper;

import com.paradise.videolibrary.api.dto.FilmmakerReadDto;
import com.paradise.videolibrary.api.mapper.Mapper;
import com.paradise.videolibrary.persistence.entity.Filmmaker;
import org.springframework.stereotype.Component;

@Component
public class FilmmakerReadMapper implements Mapper<Filmmaker, FilmmakerReadDto> {

    @Override
    public FilmmakerReadDto map(Filmmaker object) {
        return FilmmakerReadDto.builder()
                .id(object.getId())
                .firstname(object.getFirstname())
                .lastname(object.getLastname())
                .birthday(object.getBirthday())
                .build();
    }
}
