package az.huseyn.productservicedemo.repository;

import az.huseyn.productservicedemo.dto.ProductResponseDto;
import az.huseyn.productservicedemo.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {

    @Query("""
    SELECT p
    FROM ProductEntity p 
    WHERE p.category =: category
    
    
    """)
    Page<ProductEntity> getByCategory(@Param("category") String category, Pageable pageable);

    @Query("""
    SELECT p 
    FROM ProductEntity p
    WHERE p.name=:name
    """)
    Page<ProductEntity> getByName(@Param("name") String name, Pageable pageable);


    @Query("""
    SELECT p
    FROM ProductEntity p
    WHERE p.name=:name
    AND p.category=:category
        
                """)
    Page<ProductResponseDto> getByNameAndCategory(@Param("name") String name, @Param("category") String category, Pageable pageable);



}
