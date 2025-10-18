package com.depas.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.depas.demo.models.FavoritoModel;
import com.depas.demo.repositories.IFavoritoRepository;

@Service
public class FavoritoService {

    @Autowired
    private IFavoritoRepository favoritoRepository;

    public List<FavoritoModel> getAllFavoritos() {
        return favoritoRepository.findAll();
    }

    public Optional<FavoritoModel> getFavoritoById(Long id) {
        return favoritoRepository.findById(id);
    }

    public FavoritoModel saveFavorito(FavoritoModel favorito) {
        return favoritoRepository.save(favorito);
    }

    public void deleteFavorito(Long id) {
        favoritoRepository.deleteById(id);
    }

    // Métodos adicionales
    public List<FavoritoModel> getFavoritosByCliente(Long clienteId) {
        return favoritoRepository.findByClienteId(clienteId);
    }

    public List<FavoritoModel> getFavoritosByPropiedad(Long propiedadId) {
        return favoritoRepository.findByPropiedadId_propiedad(propiedadId);
    }

    public Optional<FavoritoModel> getFavoritoByClienteAndPropiedad(Long clienteId, Long propiedadId) {
        return favoritoRepository.findByClienteIdAndPropiedadId_propiedad(clienteId, propiedadId);
    }
}
