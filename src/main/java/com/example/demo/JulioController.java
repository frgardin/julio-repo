package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/julio")
class JulioController {

    private final JulioService julioService;

    @PostMapping
    ResponseEntity<JulioDTO> create(@RequestBody JulioDTO julioDTO) {
        var julio = julioService.create(julioDTO);
        return ResponseEntity.created(URI.create("/julio" + "/" + julio.id())).body(julio);
    }

    @PutMapping("/{id}")
    ResponseEntity<JulioDTO> update(@PathVariable Long id, @RequestBody JulioDTO julioDTO) {
        return ResponseEntity.ok(julioService.update(id, julioDTO));
    }

    @GetMapping("/{id}")
    ResponseEntity<JulioDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(julioService.getById(id));
    }

    @GetMapping
    ResponseEntity<Page<JulioDTO>> getPaged(PageRequestDTO pageRequestDTO) {
        return ResponseEntity.ok(julioService.getPaged(pageRequestDTO));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable Long id) {
        julioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
