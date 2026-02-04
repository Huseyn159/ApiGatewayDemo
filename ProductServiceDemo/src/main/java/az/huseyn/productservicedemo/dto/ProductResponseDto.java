package az.huseyn.productservicedemo.dto;

import lombok.Data;

@Data
public class ProductResponseDto {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private long stockQuantity;


    private String category;
}
