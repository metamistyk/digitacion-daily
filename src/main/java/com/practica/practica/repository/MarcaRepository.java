package com.practica.practica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practica.practica.entity.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Long> {

    boolean existsByNombreIgnoreCase(String nombre);

}
