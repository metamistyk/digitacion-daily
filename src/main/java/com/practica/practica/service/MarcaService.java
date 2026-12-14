package com.practica.practica.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.practica.practica.dto.MarcaRequest;
import com.practica.practica.dto.MarcaResponse;
import com.practica.practica.entity.Marca;
import com.practica.practica.mapper.MarcaMapper;
import com.practica.practica.repository.MarcaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MarcaService {

    private final MarcaRepository marcaRepository;
    private final MarcaMapper marcaMapper;

    public List<MarcaResponse> listar() {
        return marcaRepository.findAll()
                .stream()
                .map(marcaMapper::toResponse)
                .toList();
    }

    public MarcaResponse obtenerPorId(Long id) {
        Marca marca = buscarMarca(id);
        return marcaMapper.toResponse(marca);
    }

    @Transactional
    public MarcaResponse crear (MarcaRequest request){
        validarNombreDisponible(request.nombre());
        Marca marca = marcaMapper.toEntity(request);
        Marca guardada = marcaRepository.save(marca);
        return marcaMapper.toResponse(guardada);
    }

    @Transactional
    public MarcaResponse actualizar(Long id, MarcaRequest request){
       Marca marca = buscarMarca(id);
       if(!marca.getNombre().equalsIgnoreCase(request.nombre())){
        validarNombreDisponible(request.nombre());
       }
       marcaMapper.updateEntity(request, marca);
       return marcaMapper.toResponse(marca);
    }

    @Transactional
    public void eliminarMarca(Long id){
        Marca marca = buscarMarca(id);
        marcaRepository.delete(marca);
    }

    private Marca buscarMarca(Long id){
        return marcaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(
                "No existe una marca con el id " + id
            ));
    }

    private void validarNombreDisponible(String nombre){
        if (marcaRepository.existsByNombreIgnoreCase(nombre)){
            throw new RuntimeException(
                "Ya existe una marca con el nombre " + nombre
            );
        }
    }
    
}
