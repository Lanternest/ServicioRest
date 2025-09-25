package com.servrest.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


import com.servrest.dao.UsuarioDao;
import com.servrest.model.Usuario;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

	@Autowired
	private UsuarioDao usuarioDao;
	
	@GetMapping
	private List <Usuario> listar(){
		return usuarioDao.findAll();
	}
	
	@PostMapping
	public void insertar(@RequestBody Usuario usuario){
		usuarioDao.save(usuario);
	}
	
	@PutMapping
	public void modificar (@RequestBody Usuario usuario) {
		usuarioDao.save(usuario);
	}
	
	@DeleteMapping("/{id}")
	public void eliminar (@PathVariable("id") Long id) {
		usuarioDao.deleteById(id);
	}
}
