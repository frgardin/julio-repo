package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.restdocs.RestDocumentationContextProvider;
import org.springframework.restdocs.RestDocumentationExtension;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.documentationConfiguration;
import static org.springframework.restdocs.payload.PayloadDocumentation.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;


@Import(TestcontainersConfiguration.class)
@SpringBootTest
@TestPropertySource(properties = {"spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
@ExtendWith(RestDocumentationExtension.class) // Required extension
class JulioControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @BeforeEach
    public void setUp(WebApplicationContext webApplicationContext,
                      RestDocumentationContextProvider restDocumentation) {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                // This line applies the REST Docs configuration:
                .apply(documentationConfiguration(restDocumentation))
                .build();
    }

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
                .andExpect(jsonPath("$.lastName").value("silva"))
                .andDo(document("creating-julio",
                        requestFields(
                                fieldWithPath("id").description("id of julio"),
                                fieldWithPath("name").description("name of julio"),
                                fieldWithPath("lastName").description("lastName of julio")
                        ),
                        responseFields(
                                fieldWithPath("id").description("id of julio"),
                                fieldWithPath("name").description("name of julio"),
                                fieldWithPath("lastName").description("lastName of julio")
                        )));
    }
}