package com.codewithmosh.seguridadjwt.Service;

import com.codewithmosh.seguridadjwt.Models.Usuarios;
import com.codewithmosh.seguridadjwt.Repository.UsuarioRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UsuarioRepo usuarioRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuarios usuarios = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Aquí conviertes tu entidad Usuario a un objeto UserDetails
        return User.builder()
                .username(usuarios.getUsername())
                .password(usuarios.getPassword())
                .roles(usuarios.getRol()) // o lista de roles
                .build();
    }
}
