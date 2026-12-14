package com.practica.practica.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.practica.practica.dto.CategoriaRequest;
import com.practica.practica.dto.CategoriaResponse;
import com.practica.practica.entity.Categoria;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CategoriaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", defaultValue = "true")
    Categoria toEntity (CategoriaRequest request);

    CategoriaResponse toResponse(Categoria categoria);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(CategoriaRequest request, @MappingTarget Categoria categoria);
}
