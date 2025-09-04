package com.paradise.videolibrary.web.controller;

import com.paradise.videolibrary.api.dto.FilmmakerCreateDto;
import com.paradise.videolibrary.api.dto.FilmmakerReadDto;
import com.paradise.videolibrary.api.validation.group.CreateAction;
import com.paradise.videolibrary.core.service.FilmmakerService;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/filmmakers")
@RequiredArgsConstructor
public class FilmmakerController {

    private final FilmmakerService filmmakerService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public FilmmakerReadDto create(@Validated({Default.class, CreateAction.class})
                                   @RequestBody FilmmakerCreateDto filmmaker) {
        return filmmakerService.create(filmmaker);
    }
}
