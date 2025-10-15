package com.astro.enfermedades.servicio;

import com.astro.enfermedades.entiti.Usuario;
import com.astro.enfermedades.repositiorios.usuarioRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private usuarioRepo usuarioRepo;

  
    public Usuario registerUser(Usuario user) {
        // Verificar si el email ya está registrado
        if (usuarioRepo.findByEmail(user.getEmail()) != null) {
           
        }

        
        return usuarioRepo.save(user); 
    }

  
    public Usuario authenticateUser(String email, String password) {
        Usuario user = usuarioRepo.findByEmail(email); 
        if (user != null && user.getPassword().equals(password)) { 
            return user; 
        }
        return null;
    }
}
