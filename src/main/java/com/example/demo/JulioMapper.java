package com.example.demo;

public interface JulioMapper {

    JulioDTO toDTO(Julio source);
    Julio toEntity(JulioDTO source);
    Julio updateEntity(JulioDTO source, Julio saved);
}
