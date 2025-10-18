package com.depas.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.depas.demo.models.FavoritoModel;

import java.util.List;
import java.util.Optional;

@Repository
public interface IFavoritoRepository extends JpaRepository<FavoritoModel, Long> {
    // Métodos de búsqueda personalizados
    List<FavoritoModel> findByClienteId(Long clienteId);
    List<FavoritoModel> findByPropiedadId_propiedad(Long propiedadId);
    Optional<FavoritoModel> findByClienteIdAndPropiedadId_propiedad(Long clienteId, Long propiedadId);
}
