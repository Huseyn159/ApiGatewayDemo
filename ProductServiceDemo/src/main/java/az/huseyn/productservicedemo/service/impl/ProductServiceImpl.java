package az.huseyn.productservicedemo.service.impl;

import az.huseyn.productservicedemo.dto.ProductRequestDto;
import az.huseyn.productservicedemo.dto.ProductResponseDto;
import az.huseyn.productservicedemo.entity.ProductEntity;
import az.huseyn.productservicedemo.mapper.ProductMapper;
import az.huseyn.productservicedemo.repository.ProductRepository;
import az.huseyn.productservicedemo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper mapper;



    @Override
    public ProductResponseDto create(ProductRequestDto productRequestDto) {
        ProductEntity product = mapper.toEntity(productRequestDto);
        product = productRepository.save(product);
        return mapper.toDto(product);
    }

    @Override
    public ProductResponseDto get(Long id) {
        return null;
    }

    @Override
    public Page<ProductResponseDto> getAll(Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductResponseDto> getByCategory(Pageable pageable, String category) {
        return null;
    }

    @Override
    public Page<ProductResponseDto> getByName(String name, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductResponseDto> getByNameAndCategory(String name, String category, Pageable pageable) {
        return null;
    }

    @Override
    public ProductResponseDto update(Long id, ProductRequestDto productRequestDto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
