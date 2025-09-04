package com.paradise.videolibrary.web.controller;

import com.paradise.videolibrary.web.IntegrationTestBase;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static com.paradise.videolibrary.api.dto.FilmmakerCreateDto.Fields.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@RequiredArgsConstructor
class FilmmakerControllerIT extends IntegrationTestBase {

    private final MockMvc mockMvc;

    @Test
    void create() throws Exception {
        mockMvc.perform(post("/api/v1/filmmakers")
                        .param(firstname, "Tom")
                        .param(lastname, "Cruise")
                        .param(birthday, "1962-07-03")
                        .param(profession, "ACTOR")
                )
                .andExpectAll(
                        status().isCreated()
                );
    }
}
