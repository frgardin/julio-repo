package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JulioService {

    private final JulioRepository julioRepository;
    private final JulioMapper julioMapper;

    public JulioDTO getById(Long id) {
        return julioRepository.findById(id)
                .map(julioMapper::toDTO)
                .orElseThrow(() -> new IllegalArgumentException("not found"));
    }

    public Page<JulioDTO> getPaged(PageRequestDTO pageRequestDTO) {
        return julioRepository.findAll(getPageRequest(pageRequestDTO))
                .map(julioMapper::toDTO);
    }

    @Transactional
    public JulioDTO create(JulioDTO julioDTO) {
        return Optional.of(julioRepository.save(julioMapper.toEntity(julioDTO)))
                .map(julioMapper::toDTO)
                .orElseThrow(() -> new IllegalArgumentException("some error occurred"));
    }

    @Transactional
    public JulioDTO update(Long id, JulioDTO julioDTO) {
        return julioRepository.findById(id)
                .map(julio -> julioMapper.updateEntity(julioDTO, julio))
                .map(julioMapper::toDTO)
                .orElseThrow(() -> new IllegalArgumentException("some error occurred"));
    }

    @Transactional
    public void deleteById(Long id) {
        julioRepository.deleteById(id);
    }

    private static @NonNull PageRequest getPageRequest(PageRequestDTO pageRequestDTO) {
        return PageRequest.of(
                pageRequestDTO.page(),
                pageRequestDTO.pageSize(),
                Sort.by(Sort.Direction.fromString(pageRequestDTO.sortDir()),
                        pageRequestDTO.sortDir()));
    }
}
