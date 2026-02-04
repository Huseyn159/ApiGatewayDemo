package az.huseyn.productservicedemo.service;

import az.huseyn.productservicedemo.dto.ProductRequestDto;
import az.huseyn.productservicedemo.dto.ProductResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {

    ProductResponseDto create(ProductRequestDto productRequestDto);
    ProductResponseDto get(Long id);
    Page<ProductResponseDto> getAll(Pageable pageable);
    Page<ProductResponseDto> getByCategory(Pageable pageable, String category);
    Page<ProductResponseDto> getByName(String name, Pageable pageable);
    Page<ProductResponseDto> getByNameAndCategory(String name, String category, Pageable pageable);
    ProductResponseDto update(Long id,ProductRequestDto productRequestDto);
    void delete(Long id);

}
