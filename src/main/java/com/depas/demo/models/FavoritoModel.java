package com.depas.demo.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "favoritos")
public class FavoritoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_favorito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private ClienteModel cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_propiedad", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private PropiedadModel propiedad;

    @Column(name = "fecha_agregado", nullable = false)
    private LocalDateTime fecha_agregado;

    @PrePersist
    public void onPrePersist() {
        if (this.fecha_agregado == null) {
            this.fecha_agregado = LocalDateTime.now();
        }
    }

    // Constructores
    public FavoritoModel() {
    }

    public FavoritoModel(ClienteModel cliente, PropiedadModel propiedad) {
        this.cliente = cliente;
        this.propiedad = propiedad;
    }

    public FavoritoModel(Long id_favorito, ClienteModel cliente, PropiedadModel propiedad, LocalDateTime fecha_agregado) {
        this.id_favorito = id_favorito;
        this.cliente = cliente;
        this.propiedad = propiedad;
        this.fecha_agregado = fecha_agregado;
    }

    // Getters y Setters
    public Long getId_favorito() {
        return id_favorito;
    }

    public void setId_favorito(Long id_favorito) {
        this.id_favorito = id_favorito;
    }

    public ClienteModel getCliente() {
        return cliente;
    }

    public void setCliente(ClienteModel cliente) {
        this.cliente = cliente;
    }

    public PropiedadModel getPropiedad() {
        return propiedad;
    }

    public void setPropiedad(PropiedadModel propiedad) {
        this.propiedad = propiedad;
    }

    public LocalDateTime getFecha_agregado() {
        return fecha_agregado;
    }

    public void setFecha_agregado(LocalDateTime fecha_agregado) {
        this.fecha_agregado = fecha_agregado;
    }
}
