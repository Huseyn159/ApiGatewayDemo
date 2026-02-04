package az.huseyn.productservicedemo.entity;

import az.huseyn.productservicedemo.enums.Category;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "app_products")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    private long stockQuantity;

    @Enumerated(EnumType.STRING)
    private Category category;
}
