package com.paradise.videolibrary.core.mapper;

import com.paradise.videolibrary.api.mapper.Mapper;
import com.paradise.videolibrary.core.dto.FilmmakerProfessionReadDto;
import com.paradise.videolibrary.persistence.entity.FilmmakerProfession;
import org.springframework.stereotype.Component;

@Component
public class FilmmakerProfessionReadMapper implements Mapper<FilmmakerProfession, FilmmakerProfessionReadDto> {

    @Override
    public FilmmakerProfessionReadDto map(FilmmakerProfession object) {
        return FilmmakerProfessionReadDto.builder()
                .id(object.getId())
                .filmmaker(object.getFilmmaker())
                .profession(object.getProfession())
                .build();
    }
}
