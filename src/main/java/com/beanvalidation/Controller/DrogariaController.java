package com.beanvalidation.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.beanvalidation.Entities.Drogaria;
import com.beanvalidation.Service.DrogariaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/drogaria")
@Validated
public class DrogariaController {

	private final DrogariaService drogariaService;

	public DrogariaController(DrogariaService drogariaService) {
		this.drogariaService = drogariaService;
	}

	@GetMapping
	public ResponseEntity<List<Drogaria>> listar() {
		return ResponseEntity.ok(drogariaService.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Drogaria> buscar(@PathVariable Long id) {

		return drogariaService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Drogaria> salvar(@Valid @RequestBody Drogaria drogaria) {

		return ResponseEntity.status(HttpStatus.CREATED).body(drogariaService.salvar(drogaria));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> atualizar(@PathVariable Long id, @Valid @RequestBody Drogaria drogaria) {

		return drogariaService.atualizar(id, drogaria).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {

		if (drogariaService.deletar(id)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}