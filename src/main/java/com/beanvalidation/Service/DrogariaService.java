package com.beanvalidation.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.beanvalidation.Entities.Drogaria;
import com.beanvalidation.Repository.DrogariaRepository;

@Service
public class DrogariaService {

	private final DrogariaRepository drogariaRepository;

	public DrogariaService(DrogariaRepository drogariaRepository) {
		this.drogariaRepository = drogariaRepository;
	}

	public List<Drogaria> listarTodos() {
		return drogariaRepository.findAll();
	}

	public Optional<Drogaria> buscarPorId(Long id) {
		return drogariaRepository.findById(id);
	}

	public Drogaria salvar(Drogaria drogaria) {
		return drogariaRepository.save(drogaria);
	}

	public Optional<Drogaria> atualizar(Long id, Drogaria drogaria) {

		return drogariaRepository.findById(id).map(existente -> {
			drogaria.setId(id);
			return drogariaRepository.save(drogaria);
		});
	}

	public boolean deletar(Long id) {

		return drogariaRepository.findById(id).map(existente -> {
			drogariaRepository.deleteById(id);
			return true;
		}).orElse(false);
	}
}
