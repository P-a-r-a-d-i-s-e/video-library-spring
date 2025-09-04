package com.paradise.videolibrary.core.mapper;

import com.paradise.videolibrary.api.dto.FilmmakerCreateDto;
import com.paradise.videolibrary.api.mapper.Mapper;
import com.paradise.videolibrary.persistence.entity.Filmmaker;
import org.springframework.stereotype.Component;

@Component
public class FilmmakerCreateMapper implements Mapper<FilmmakerCreateDto, Filmmaker> {

    @Override
    public Filmmaker map(FilmmakerCreateDto object) {
        return Filmmaker.builder()
                .firstname(object.getFirstname())
                .lastname(object.getLastname())
                .birthday(object.getBirthday())
                .build();
    }
}
