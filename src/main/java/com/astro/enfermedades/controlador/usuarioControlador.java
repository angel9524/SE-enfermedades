package com.astro.enfermedades.controlador;
import java.util.Collections;
import com.astro.enfermedades.entiti.Usuario;
import com.astro.enfermedades.servicio.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/usuarios")
public class usuarioControlador {

    @Autowired
    private UsuarioService usuarioService;

    // Registro de usuario
       @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario user) {
        try {
            Usuario registrado = usuarioService.registerUser(user);
            return ResponseEntity.ok().body(registrado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("mensaje", e.getMessage()));
        }
    }
    // Autenticación de usuario
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestParam String email, @RequestParam String password) {
    Usuario user = usuarioService.authenticateUser(email, password);
    if (user != null) {
        return ResponseEntity.ok(user); // Usuario autenticado correctamente
    } else {
        return ResponseEntity.status(401).body("Credenciales inválidas"); // Error si no se encuentra el usuario
    }
}

}
