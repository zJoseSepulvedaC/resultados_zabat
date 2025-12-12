package com.zabat.resultados_zabat.service;

import com.zabat.resultados_zabat.model.ResultadoAnalisis;
import com.zabat.resultados_zabat.repository.ResultadoAnalisisRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResultadoAnalisisService {

    private final ResultadoAnalisisRepository repository;

    public ResultadoAnalisisService(ResultadoAnalisisRepository repository) {
        this.repository = repository;
    }

    public List<ResultadoAnalisis> findAll() {
        return repository.findAll();
    }

    public Optional<ResultadoAnalisis> findById(Long id) {
        return repository.findById(id);
    }

    public List<ResultadoAnalisis> findByOrdenId(Long ordenId) {
        return repository.findByOrdenId(ordenId);
    }

    public ResultadoAnalisis save(ResultadoAnalisis resultado) {
        return repository.save(resultado);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
