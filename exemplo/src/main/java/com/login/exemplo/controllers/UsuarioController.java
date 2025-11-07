package com.login.exemplo.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.login.exemplo.dto.UsuarioRequestDTO;
import com.login.exemplo.dto.UsuarioResponseDTO;
import com.login.exemplo.entity.Usuario;
import com.login.exemplo.repositories.UsuarioRepository;

import jakarta.validation.Valid;

@RestController
public class UsuarioController {

	@Autowired
	UsuarioRepository usuarioRepository;

	@PostMapping(value = "usuario/cadastro")
	public ResponseEntity<Usuario> SaveUser(@Valid @RequestBody UsuarioRequestDTO user) {
		Usuario usuario = new Usuario(user.getName(), user.getEmail(), user.getPassword());
		usuarioRepository.save(usuario);
		return ResponseEntity.ok(usuario);
	}

	@PostMapping(value = "login")
	public ResponseEntity<?> login(@Valid @RequestBody UsuarioRequestDTO user) {
		Usuario findUser = usuarioRepository.findByEmail(user.getEmail());
		if (findUser == null) {
			return ResponseEntity.ok("Usuário não encontrado");
		} else {
			if (findUser.getPassword().equals(user.getPassword())) {
				return ResponseEntity.ok("Logado com sucesso!!");
			} else {
				return ResponseEntity.ok("Senha incorreta");

			}
		}
	}

	@GetMapping(value = "usuarios1")
	public List<UsuarioResponseDTO> listarUsuarios1() {
		List<Usuario> usuarios = usuarioRepository.findAll();
		List<UsuarioResponseDTO> listaDeUsuarios = usuarios.stream().map(UsuarioResponseDTO::new).toList();
//      List<UsuarioResponseDTO> listaDeUsuarios = new ArrayList();
//	    for (Usuario usuario : usuarios) {
//	    	listaDeUsuarios.add(new UsuarioResponseDTO(usuario));
//	    }
		return listaDeUsuarios;
	}

	@GetMapping(value = "{id}")
	public ResponseEntity<?> usuarioPorId(@PathVariable int id) {
		Optional<Usuario> usuario = usuarioRepository.findById(id);
		if (usuario.isPresent()) {
			UsuarioResponseDTO user = new UsuarioResponseDTO(usuario.get());
			return ResponseEntity.ok(user);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não encontrado");
		}
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<?> deletar(@PathVariable int id) {
		if (usuarioRepository.existsById(id)) {
			usuarioRepository.deleteById(id);
			return ResponseEntity.status(HttpStatus.OK).body("Excluído com Sucesso!"); // 204
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse ID não existe"); // 404
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> atualizar(@PathVariable int id, @Valid @RequestBody UsuarioRequestDTO atualizarUsuario) {
		Optional<Usuario> UsuarioExistente = usuarioRepository.findById(id);

		if (UsuarioExistente.isPresent()) {
			Usuario Usuario = UsuarioExistente.get();
			Usuario.setName(atualizarUsuario.getName());
			Usuario.setPassword(atualizarUsuario.getPassword());
			usuarioRepository.save(Usuario);
			return ResponseEntity.ok(Usuario);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse ID não existe");
		}
	}
}
