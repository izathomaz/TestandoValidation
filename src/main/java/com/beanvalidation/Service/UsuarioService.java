package com.beanvalidation.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.beanvalidation.Entities.Usuario;
import com.beanvalidation.Repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> atualizar(Long id, Usuario usuario) {

        return usuarioRepository.findById(id)
                .map(existente -> {
                    usuario.setId(id);
                    return usuarioRepository.save(usuario);
                });
    }

    public boolean deletar(Long id) {

        return usuarioRepository.findById(id)
                .map(existente -> {
                    usuarioRepository.deleteById(id);
                    return true;
                })
                .orElse(false);
    }
}