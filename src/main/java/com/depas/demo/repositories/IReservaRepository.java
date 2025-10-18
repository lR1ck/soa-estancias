package com.depas.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.depas.demo.models.ReservaModel;

import java.util.List;

@Repository
public interface IReservaRepository extends JpaRepository<ReservaModel, Long> {
    // Métodos de búsqueda personalizados
    List<ReservaModel> findByClienteId(Long clienteId);
    List<ReservaModel> findByPropiedadId_propiedad(Long propiedadId);
    List<ReservaModel> findByEstado_reservacion(ReservaModel.EstadoReservacion estado);
}
