package com.astro.enfermedades.servicio;

import org.springframework.stereotype.Service;
import com.astro.enfermedades.entiti.enfermedades;

import java.util.List;
import java.util.Optional;

public interface IServicioEnfermedad {

    List<enfermedades> listarEnfermedades();

    Optional<enfermedades> buscarEnfermedadesPorId(Long id);

    enfermedades guardarEnfermedades(enfermedades enfermedad);

    void eliminarEnfermedades(Long id);

}
