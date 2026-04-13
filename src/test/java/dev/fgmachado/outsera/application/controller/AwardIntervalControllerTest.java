package dev.fgmachado.outsera.application.controller;

import dev.fgmachado.outsera.application.dto.AwardIntervalDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AwardIntervalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnExpectedJson() throws Exception {
        InputStream inputStream = new ClassPathResource("files/default-movielist-result.json").getInputStream();

        AwardIntervalDto expected = objectMapper.readValue(inputStream, AwardIntervalDto.class);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/awards/intervals"))
                .andExpect(status().isOk())
                .andReturn();

        String responseJson = result.getResponse().getContentAsString();

        AwardIntervalDto response =
                objectMapper.readValue(responseJson, AwardIntervalDto.class);

        assertThat(response).isEqualTo(expected);
    }

}