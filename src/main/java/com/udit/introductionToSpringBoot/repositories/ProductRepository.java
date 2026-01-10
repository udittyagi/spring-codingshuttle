package com.udit.introductionToSpringBoot.repositories;

import com.udit.introductionToSpringBoot.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByPriceLessThan(BigDecimal price);
    List<ProductEntity> findByTitleOrPrice(String title, BigDecimal price);
    List<ProductEntity> findByTitleContainingIgnoreCase(String title);

    //Can get single item bcoz there is unique constraint on combined value of title and price
    @Query("select p from ProductEntity p where p.title=:title and p.price=:price")
    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);
}
