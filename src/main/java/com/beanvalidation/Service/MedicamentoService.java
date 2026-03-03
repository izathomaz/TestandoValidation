package com.beanvalidation.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.beanvalidation.Entities.Medicamento;
import com.beanvalidation.Repository.MedicamentoRepository;

@Service
public class MedicamentoService {

	private final MedicamentoRepository medicamentoRepository;

	public MedicamentoService(MedicamentoRepository medicamentoRepository) {
		this.medicamentoRepository = medicamentoRepository;
	}

	public List<Medicamento> listarTodos() {
		return medicamentoRepository.findAll();
	}

	public Optional<Medicamento> buscarPorId(Long id) {
		return medicamentoRepository.findById(id);
	}

	public Medicamento salvar(Medicamento medicamento) {
		return medicamentoRepository.save(medicamento);
	}

	public Optional<Medicamento> atualizar(Long id, Medicamento medicamento) {

		return medicamentoRepository.findById(id).map(existente -> {
			medicamento.setId(id);
			return medicamentoRepository.save(medicamento);
		});
	}

	public boolean deletar(Long id) {

		return medicamentoRepository.findById(id).map(existente -> {
			medicamentoRepository.deleteById(id);
			return true;
		}).orElse(false);
	}
}