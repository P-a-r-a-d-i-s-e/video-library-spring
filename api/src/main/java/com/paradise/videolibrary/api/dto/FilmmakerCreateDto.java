package com.paradise.videolibrary.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Value;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Value
@Builder
@FieldNameConstants
public class FilmmakerCreateDto {

    @NotBlank
    @Size(max = 128)
    String firstname;

    @Size(max = 128)
    @NotBlank
    String lastname;

    @NotEmpty
    LocalDate birthday;

    @NotBlank
    String profession;
}
