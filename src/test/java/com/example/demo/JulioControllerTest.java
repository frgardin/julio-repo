package com.example.demo;

import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@Import(TestcontainersConfiguration.class)
@SpringBootTest
@TestPropertySource(properties = {"spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
class JulioControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldCreate() throws Exception {
        JulioDTO julioDTO = new JulioDTO(null, "julio", "silva");

        mockMvc.perform(post("/julio")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON)) // Set the content type
                        .content(objectMapper.writeValueAsString(julioDTO)) // Set the request body as JSON string
                        .accept(String.valueOf(MediaType.APPLICATION_JSON))) // Set the expected response type
                .andExpect(status().isCreated()) // Check the HTTP status code (e.g., 201 Created)
                .andExpect(jsonPath("$.id").exists()) // Use JsonPath to verify the response body content
                .andExpect(jsonPath("$.name").value("julio"))
                .andExpect(jsonPath("$.lastName").value("silva"));
    }
}