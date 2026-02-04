package az.huseyn.productservicedemo.dto;

import az.huseyn.productservicedemo.enums.Category;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {


    @NotBlank(message = "Enter product name")
    private String name;

    @NotBlank(message = "Enter description")
    private String description;

    @Min(value = 1,message = "Must be greater than 1")
    private Double price;

    @Min(value = 1,message = "Must be greater than 1")
    private long stockQuantity;

    @NotBlank(message = "Enter category")
    private String category;
}
