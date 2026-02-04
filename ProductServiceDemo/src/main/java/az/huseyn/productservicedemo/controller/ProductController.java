package az.huseyn.productservicedemo.controller;

import az.huseyn.productservicedemo.dto.ProductRequestDto;
import az.huseyn.productservicedemo.dto.ProductResponseDto;
import az.huseyn.productservicedemo.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
   private final ProductService productService;

    @GetMapping
    public String getOrders() {
        return "Order List";
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody @Valid ProductRequestDto productRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(productRequestDto));
    }
}
