package com.practica.practica.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.practica.practica.dto.CategoriaRequest;
import com.practica.practica.dto.CategoriaResponse;
import com.practica.practica.entity.Categoria;
import com.practica.practica.mapper.CategoriaMapper;
import com.practica.practica.repository.CategoriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public List<CategoriaResponse> listar(){
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaMapper::toResponse)
                .toList();
    }

    public CategoriaResponse obtenerPorId(Long id){
        Categoria categoria = buscarPorId(id);
        return categoriaMapper.toResponse(categoria);
    }

    @Transactional
    public CategoriaResponse crear(CategoriaRequest request){
        buscarPorNombre(request.nombre());
        Categoria categoria = categoriaMapper.toEntity(request);
        Categoria creada = categoriaRepository.save(categoria);
        return categoriaMapper.toResponse(creada);
    }

    @Transactional
    public CategoriaResponse actualizar(Long id, CategoriaRequest request){
        Categoria categoria = buscarPorId(id);
        if(!categoria.getNombre().equalsIgnoreCase(request.nombre())){
            buscarPorNombre(request.nombre());
        }
        categoriaMapper.updateEntity(request, categoria);
        return categoriaMapper.toResponse(categoria);
    }

    @Transactional
    public void eliminar(Long id){
        Categoria categoria = buscarPorId(id);
        categoriaRepository.delete(categoria);
    }

    private Categoria buscarPorId(Long id){
        return categoriaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(
               "No existe una categoria con id " + id 
            ));
    }
    
    private void buscarPorNombre(String nombre){
        if(categoriaRepository.existsByNombreIgnoreCase(nombre)){
            throw new RuntimeException(
                "Ya existe una categoria con el nombre " + nombre
            );
        }
    }

}
