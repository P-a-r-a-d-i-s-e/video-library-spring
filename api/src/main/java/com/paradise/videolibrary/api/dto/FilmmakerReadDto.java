package com.paradise.videolibrary.api.dto;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class FilmmakerReadDto {

    Long id;
    String firstname;
    String lastname;
    LocalDate birthday;
}

