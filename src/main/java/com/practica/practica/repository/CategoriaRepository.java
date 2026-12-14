package com.practica.practica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practica.practica.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNombreIgnoreCase(String nombre);    

}
