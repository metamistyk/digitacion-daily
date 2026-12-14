package com.practica.practica.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.practica.practica.dto.MarcaRequest;
import com.practica.practica.dto.MarcaResponse;
import com.practica.practica.entity.Marca;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface MarcaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", defaultValue = "true")
    Marca toEntity(MarcaRequest request);

    MarcaResponse toResponse(Marca marca);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(MarcaRequest request, @MappingTarget Marca marca);

}
