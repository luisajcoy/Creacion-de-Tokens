package com.codewithmosh.seguridadjwt.Repository;

import com.codewithmosh.seguridadjwt.Models.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepo extends JpaRepository<Usuarios,Long>{
    Optional<Usuarios> findByUsername(String username);
}
