package com.zabat.resultados_zabat.controller;

import com.zabat.resultados_zabat.model.ResultadoAnalisis;
import com.zabat.resultados_zabat.service.ResultadoAnalisisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resultados")
@CrossOrigin("*")
public class ResultadoAnalisisController {

    private final ResultadoAnalisisService service;

    public ResultadoAnalisisController(ResultadoAnalisisService service) {
        this.service = service;
    }

    @GetMapping
    public List<ResultadoAnalisis> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResultadoAnalisis> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/orden/{ordenId}")
    public List<ResultadoAnalisis> getByOrdenId(@PathVariable Long ordenId) {
        return service.findByOrdenId(ordenId);
    }

    @PostMapping
    public ResultadoAnalisis create(@RequestBody ResultadoAnalisis resultado) {
        return service.save(resultado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResultadoAnalisis> update(@PathVariable Long id, @RequestBody ResultadoAnalisis nuevo) {
        return service.findById(id).map(r -> {
            r.setDescripcion(nuevo.getDescripcion());
            r.setArchivoUrl(nuevo.getArchivoUrl());
            r.setEstado(nuevo.getEstado());
            return ResponseEntity.ok(service.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
