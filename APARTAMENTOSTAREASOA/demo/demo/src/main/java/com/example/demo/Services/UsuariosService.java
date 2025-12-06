package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.UsuariosModel;
import com.example.demo.Repositories.IUsuariosRepository;

@Service
public class UsuariosService {
    @Autowired
    private IUsuariosRepository usuariosRepository;

    /**
     * Obtiene todos los usuarios del sistema.
     * 
     * @return Lista de todos los usuarios
     */
    public List<UsuariosModel> getAllUsuarios() {
        return usuariosRepository.findAll();
    }

    public Optional<UsuariosModel> getUsuarioById(Long id) {
        return usuariosRepository.findById(id);
    }

    public UsuariosModel saveUsuario(UsuariosModel usuario) {
        return usuariosRepository.save(usuario);
    }

    public void deleteUsuario(Long id) {
        usuariosRepository.deleteById(id);
    }

}
