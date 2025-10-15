package com.astro.enfermedades.servicio;

import com.astro.enfermedades.entiti.enfermedades;
import com.astro.enfermedades.repositiorios.enfermedadRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnfermedadServicio implements IServicioEnfermedad{

    @Autowired
    private enfermedadRepo repo;


    @Override
    public List<enfermedades> listarEnfermedades() {
        return repo.findAll();
    }

    @Override
    public Optional<enfermedades> buscarEnfermedadesPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public enfermedades guardarEnfermedades(enfermedades enfermedad) {
        return repo.save(enfermedad);
    }

    @Override
    public void eliminarEnfermedades(Long id) {
        repo.deleteById(id);

    }
}
