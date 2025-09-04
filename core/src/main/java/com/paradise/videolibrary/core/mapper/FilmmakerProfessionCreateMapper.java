package com.paradise.videolibrary.core.mapper;

import com.paradise.videolibrary.api.mapper.Mapper;
import com.paradise.videolibrary.core.dto.FilmmakerProfessionCreateDto;
import com.paradise.videolibrary.persistence.entity.FilmmakerProfession;
import org.springframework.stereotype.Component;

@Component
public class FilmmakerProfessionCreateMapper implements Mapper<FilmmakerProfessionCreateDto, FilmmakerProfession> {

    @Override
    public FilmmakerProfession map(FilmmakerProfessionCreateDto object) {
        return FilmmakerProfession.builder()
                .filmmaker(object.getFilmmaker())
                .profession(object.getProfession())
                .build();
    }
}
