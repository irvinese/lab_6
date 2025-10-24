package com.elkabani.firstspringboot.mapper;

import com.elkabani.firstspringboot.Dto.ProductDto;
import com.elkabani.firstspringboot.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.math.BigDecimal;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product product);
    Product toEntity(ProductDto productDto);
    void update(ProductDto productDto, @MappingTarget Product product);
}
