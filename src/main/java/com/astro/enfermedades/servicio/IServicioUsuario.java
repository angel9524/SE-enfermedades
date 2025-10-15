package com.astro.enfermedades.servicio;

import com.astro.enfermedades.entiti.Usuario;
import java.util.Optional;

public interface IServicioUsuario {

    Usuario registrarUsuario(Usuario user);

    Optional<Usuario> buscarUsuarioPorEmail(String email);

    Usuario autenticarUsuario(String email, String password);
}
