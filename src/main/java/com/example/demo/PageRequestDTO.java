package com.example.demo;

public record PageRequestDTO(int page, int pageSize, String sortBy, String sortDir){
}
