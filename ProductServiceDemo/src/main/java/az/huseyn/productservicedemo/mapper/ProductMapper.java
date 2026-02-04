package az.huseyn.productservicedemo.mapper;

import az.huseyn.productservicedemo.dto.ProductRequestDto;
import az.huseyn.productservicedemo.dto.ProductResponseDto;
import az.huseyn.productservicedemo.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",  imports = az.huseyn.productservicedemo.enums.Category.class)
public interface ProductMapper {

    @Mapping(
            target = "category",
            expression = "java(Category.valueOf(dto.getCategory().toUpperCase()))"
    )
    ProductEntity toEntity(ProductRequestDto dto);


    @Mapping(
            target = "category",
            expression = "java(entity.getCategory().name())"
    )
    ProductResponseDto toDto(ProductEntity entity);

}
