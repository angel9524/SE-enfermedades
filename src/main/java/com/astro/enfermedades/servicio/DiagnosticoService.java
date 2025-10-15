package com.astro.enfermedades.servicio;

import com.astro.enfermedades.entiti.Diagnostico;
import com.astro.enfermedades.entiti.Usuario;
import com.astro.enfermedades.repositiorios.DiagnosticoRepository;
import com.astro.enfermedades.repositiorios.usuarioRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.io.IOException;

@Service
public class DiagnosticoService {

    @Autowired
    private DiagnosticoRepository diagnosticoRepo;

    @Autowired
    private usuarioRepo usuarioRepo;

    public Diagnostico guardarDiagnostico(Long usuarioId, MultipartFile archivoPdf) throws IOException {
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Diagnostico diagnostico = new Diagnostico();
        diagnostico.setUsuario(usuario);
        diagnostico.setPdf(archivoPdf.getBytes());

        return diagnosticoRepo.save(diagnostico);
    }
    public List<Diagnostico> obtenerDiagnosticosPorUsuario(Long usuarioId) {
    return diagnosticoRepo.findByUsuarioId(usuarioId);
}

}
