package com.depas.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.depas.demo.models.DisponibilidadModel;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IDisponibilidadRepository extends JpaRepository<DisponibilidadModel, Long> {
    // Métodos de búsqueda personalizados
    List<DisponibilidadModel> findByPropiedadId_propiedad(Long propiedadId);
    List<DisponibilidadModel> findByDisponible(Boolean disponible);
    List<DisponibilidadModel> findByPropiedadId_propiedadAndDisponible(Long propiedadId, Boolean disponible);
    List<DisponibilidadModel> findByFecha_inicioBetween(LocalDateTime inicio, LocalDateTime fin);
}
