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

import com.beanvalidation.Entities.Medicamento;
import com.beanvalidation.Service.MedicamentoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/medicamento")
@Validated
public class MedicamentoController {

	private final MedicamentoService medicamentoService;

	public MedicamentoController(MedicamentoService medicamentoService) {
		this.medicamentoService = medicamentoService;
	}

	@GetMapping
	public ResponseEntity<List<Medicamento>> listar() {
		return ResponseEntity.ok(medicamentoService.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Medicamento> buscar(@PathVariable Long id) {

		return medicamentoService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Medicamento> salvar(@Valid @RequestBody Medicamento medicamento) {

		return ResponseEntity.status(HttpStatus.CREATED).body(medicamentoService.salvar(medicamento));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Medicamento> atualizar(@PathVariable Long id, @Valid @RequestBody Medicamento medicamento) {

		return medicamentoService.atualizar(id, medicamento).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {

		if (medicamentoService.deletar(id)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}