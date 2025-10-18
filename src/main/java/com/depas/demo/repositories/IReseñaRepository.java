package com.depas.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.depas.demo.models.ReseñaModel;

import java.util.List;

@Repository
public interface IReseñaRepository extends JpaRepository<ReseñaModel, Long> {
    // Métodos de búsqueda personalizados
    List<ReseñaModel> findByPropiedadId_propiedad(Long propiedadId);
    List<ReseñaModel> findByClienteId(Long clienteId);
    List<ReseñaModel> findByCalificacion(Integer calificacion);
}
