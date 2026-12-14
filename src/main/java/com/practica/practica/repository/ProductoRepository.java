package com.practica.practica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practica.practica.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
