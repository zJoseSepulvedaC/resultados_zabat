package com.zabat.resultados_zabat.repository;

import com.zabat.resultados_zabat.model.ResultadoAnalisis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultadoAnalisisRepository extends JpaRepository<ResultadoAnalisis, Long> {

    List<ResultadoAnalisis> findByOrdenId(Long ordenId);
}
