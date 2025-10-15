package com.astro.enfermedades.repositiorios;
import com.astro.enfermedades.entiti.Diagnostico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DiagnosticoRepository extends JpaRepository<Diagnostico, Long> {
    List<Diagnostico> findByUsuarioId(Long usuarioId);
}
