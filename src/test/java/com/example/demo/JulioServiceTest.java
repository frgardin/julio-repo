package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JulioServiceTest {

    @Mock
    JulioRepository julioRepository;
    @Mock
    JulioMapper julioMapper;
    @InjectMocks
    JulioService julioService;

    @Test
    void test() {
        JulioDTO julioDTO = new JulioDTO(1L, "julio", "silva");
        Julio julio = new Julio();
        julio.setId(1L);
        julio.setName("julio");
        julio.setLastName("silva");

        when(julioMapper.toEntity(julioDTO)).thenReturn(julio);
        when(julioRepository.save(julio)).thenReturn(julio);
        when(julioMapper.toDTO(julio)).thenReturn(julioDTO);

        JulioDTO response = julioService.create(julioDTO);

        assertEquals(response, julioDTO);
    }
}