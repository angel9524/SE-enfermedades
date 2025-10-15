package com.astro.enfermedades.controlador;
import java.util.Optional;

import com.astro.enfermedades.entiti.enfermedades;
import com.astro.enfermedades.servicio.EnfermedadServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController

@RequestMapping("/api/enfermedades") // Ruta base para las peticiones

@CrossOrigin(origins = "*")
public class enfermedadControlador {

    @Autowired
    private EnfermedadServicio servicio;

    // Método para listar todas las enfermedades
    @GetMapping
    public ResponseEntity<Map<String, Object>> listar() {
        Map<String, Object> respuesta = new HashMap<>();
        try {
            List<enfermedades> enfermedadesList = servicio.listarEnfermedades();
            respuesta.put("enfermedades", enfermedadesList);
            respuesta.put("mensaje", "Se listaron las enfermedades correctamente");
            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            respuesta.put("error", e.getMessage());
            respuesta.put("mensaje", "Error al listar las enfermedades");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        }
    }


    @PostMapping("/crear")
    public ResponseEntity<Map<String, Object>> crearEnfermedad(@RequestBody Map<String, Object> payload) {
        Map<String, Object> respuesta = new HashMap<>();
        try {
            enfermedades enfermedad = new enfermedades();
            enfermedad.setEnfemedad((String) payload.get("enfermedad"));
            enfermedad.setCausa((String) payload.get("causa"));
            enfermedad.setTratamiento((String) payload.get("tratamiento"));
            enfermedad.setSintomas((List<String>) payload.get("sintomas"));

            servicio.guardarEnfermedades(enfermedad);

            respuesta.put("mensaje", "Enfermedad creada con éxito");
            respuesta.put("enfermedad", enfermedad);
            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
        } catch (Exception e) {
            respuesta.put("error", e.getMessage());
            respuesta.put("mensaje", "No se pudo crear la enfermedad");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        }
    }

    @PostMapping("/diagnostico")
    public ResponseEntity<Map<String, Object>> obtenerDiagnosticoEnfermedad(@RequestBody List<String> respuestas) {
        Map<String, Object> respuesta = new HashMap<>();
        try {
            // Obtener las enfermedades del servicio
            List<enfermedades> enfermedades = servicio.listarEnfermedades();

            // Mapa para almacenar las coincidencias por enfermedad
            Map<enfermedades, Integer> coincidencias = new HashMap<>();

            // Recorrer las enfermedades y contar las coincidencias con las respuestas
            for (enfermedades enfermedad : enfermedades) {
                List<String> sintomasEnfermedad = enfermedad.getSintomas(); // Obtener los síntomas de la enfermedad
                int contador = 0;

                // Comparar los síntomas de la enfermedad con las respuestas del usuario
                for (String sintoma : sintomasEnfermedad) {
                    // Si el sintoma está en las respuestas seleccionadas, incrementar el contador
                    if (respuestas.contains(sintoma)) {
                        contador++;
                    }
                }
                coincidencias.put(enfermedad, contador);
            }

            // Encontrar la enfermedad con más coincidencias
            enfermedades enfermedadConMayorCoincidencia = null;
            int maxCoincidencias = 0;

            for (Map.Entry<enfermedades, Integer> entry : coincidencias.entrySet()) {
                if (entry.getValue() > maxCoincidencias) {
                    maxCoincidencias = entry.getValue();
                    enfermedadConMayorCoincidencia = entry.getKey();
                }
            }

            // Si no hay coincidencias significativas
            if (maxCoincidencias == 0 || enfermedadConMayorCoincidencia == null) {
                respuesta.put("mensaje", "No se pudo diagnosticar ninguna enfermedad con las respuestas proporcionadas.");
                return ResponseEntity.ok(respuesta);
            }

            // Devolver la enfermedad con mayor coincidencia
            respuesta.put("mensaje", "La enfermedad se diagnosticó con base en las respuestas.");
            respuesta.put("enfermedad", enfermedadConMayorCoincidencia.getEnfemedad());
            respuesta.put("causa", enfermedadConMayorCoincidencia.getCausa());
            respuesta.put("tratamiento", enfermedadConMayorCoincidencia.getTratamiento());
            respuesta.put("coincidencias", maxCoincidencias);
            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            respuesta.put("error", e.getMessage());
            respuesta.put("mensaje", "Error al procesar el diagnóstico.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
}
}
    @PutMapping("/editar/{id}")
    public ResponseEntity<Map<String, Object>> editar(@PathVariable Long id, @RequestBody enfermedades enfermedades){

        Map<String, Object> respuesta = new HashMap<>();
        try {
            Optional<enfermedades> op = servicio.buscarEnfermedadesPorId(id);
            if (op.isPresent()) {
                enfermedades enfermedadesBd = op.get();
                enfermedadesBd.setEnfemedad(enfermedades.getEnfemedad());
                enfermedadesBd.setCausa(enfermedades.getCausa());
                enfermedadesBd.setSintomas(enfermedades.getSintomas());
                enfermedadesBd.setTratamiento(enfermedades.getTratamiento());
                enfermedadesBd = servicio.guardarEnfermedades(enfermedadesBd);
                respuesta.put("enfermedades", enfermedadesBd);
                respuesta.put("mensaje", "Enfermedad editada correctamente");
                return ResponseEntity.ok(respuesta);
            }
            respuesta.put("error", "error al editar la enfermedad");
            return ResponseEntity.badRequest().body(respuesta);
        }catch (Exception e) {
            respuesta.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        }

    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id){
        Map<String, Object> respuesta = new HashMap<>();
        try {
            Optional<enfermedades> op = servicio.buscarEnfermedadesPorId(id);
            if (op.isPresent()) {
                servicio.eliminarEnfermedades(id);
                respuesta.put("mensaje", "Enfermedad eliminada correctamente");
                return ResponseEntity.ok(respuesta);
            }
            respuesta.put("error", "error al eliminar la enfermedad");
            return ResponseEntity.badRequest().body(respuesta);
        }catch (Exception e) {
            respuesta.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
       }
    }

}
