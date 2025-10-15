package com.astro.enfermedades.repositiorios;
import com.astro.enfermedades.entiti.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface usuarioRepo extends JpaRepository<Usuario, Long> {
    Usuario findByEmail(String email); 
}