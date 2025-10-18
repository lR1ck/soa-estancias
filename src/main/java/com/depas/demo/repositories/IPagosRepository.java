package com.depas.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.depas.demo.models.PagosModel;

import java.util.List;

@Repository
public interface IPagosRepository extends JpaRepository<PagosModel, Long> {
    // Métodos de búsqueda personalizados
    List<PagosModel> findByReservaId_reservacion(Long reservaId);
    List<PagosModel> findByEstado_pago(PagosModel.EstadoPago estado);
    List<PagosModel> findByMetodo_pago(PagosModel.MetodoPago metodo);
}
