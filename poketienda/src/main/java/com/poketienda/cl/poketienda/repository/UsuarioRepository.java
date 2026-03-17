package com.poketienda.cl.poketienda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.poketienda.cl.poketienda.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    List<Usuario> findByActivoTrue();
}
