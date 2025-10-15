package com.astro.enfermedades.controlador;
import java.util.Map;
import com.astro.enfermedades.entiti.Diagnostico;
import com.astro.enfermedades.servicio.DiagnosticoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

@RestController
@RequestMapping("/api/diagnosticos")
@CrossOrigin("*")
public class DiagnosticoController {

    @Autowired
    private DiagnosticoService diagnosticoService;

   @PostMapping("/subir/{usuarioId}")
public ResponseEntity<?> subirDiagnostico(@PathVariable Long usuarioId,
                                          @RequestParam("pdf") MultipartFile pdf) {
    try {
        Diagnostico diag = diagnosticoService.guardarDiagnostico(usuarioId, pdf);
        return ResponseEntity.ok(Map.of("mensaje", "Diagnóstico guardado con ID: " + diag.getId()));
    } catch (Exception e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
}
@GetMapping("/usuario/{usuarioId}")
public ResponseEntity<?> obtenerDiagnosticosPorUsuario(@PathVariable Long usuarioId) {
    try {
        List<Diagnostico> lista = diagnosticoService.obtenerDiagnosticosPorUsuario(usuarioId);

        if (lista == null || lista.isEmpty()) {
          
            return ResponseEntity.status(404)
                    .body(Collections.singletonMap("error", "No se encontraron diagnósticos para el usuario con ID " + usuarioId));
        }

        return ResponseEntity.ok(lista);

    } catch (IllegalArgumentException ex) {
     
        return ResponseEntity.badRequest()
                .body(Collections.singletonMap("error", "Parámetros inválidos: " + ex.getMessage()));
    } catch (Exception e) {
        // Error inesperado del servidor
        return ResponseEntity.status(500)
                .body(Collections.singletonMap("error", "Error interno del servidor: " + e.getMessage()));
    }
}


}
