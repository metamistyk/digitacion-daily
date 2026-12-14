package com.practica.practica.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.practica.practica.dto.ProductoRequest;
import com.practica.practica.dto.ProductoResponse;
import com.practica.practica.entity.Producto;

@Mapper(componentModel = "spring", 
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        uses = {MarcaMapper.class, CategoriaMapper.class})
public interface ProductoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", defaultValue = "true")
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    Producto toEntity(ProductoRequest request);

    ProductoResponse toResponse (Producto producto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    void updateEntity(ProductoRequest request, @MappingTarget Producto producto);
}
