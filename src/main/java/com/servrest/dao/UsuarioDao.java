package com.servrest.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.servrest.model.Usuario;

public interface UsuarioDao extends JpaRepository<Usuario,Long> {

}
