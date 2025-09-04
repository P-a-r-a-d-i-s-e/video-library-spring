package com.paradise.videolibrary.core.dto;

import com.paradise.videolibrary.persistence.entity.Filmmaker;
import com.paradise.videolibrary.persistence.entity.Profession;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FilmmakerProfessionReadDto {

    Long id;
    Filmmaker filmmaker;
    Profession profession;
}
