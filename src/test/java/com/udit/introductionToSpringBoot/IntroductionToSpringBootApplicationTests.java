package com.udit.introductionToSpringBoot;

import com.udit.introductionToSpringBoot.entities.ProductEntity;
import com.udit.introductionToSpringBoot.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class IntroductionToSpringBootApplicationTests {

	@Autowired
	private ProductRepository productRepository;
	@Test
	void contextLoads() {
	}

	@Test
	void getProductById() {
		ProductEntity product = productRepository.findById(1L).orElse(null);
		System.out.println(product);
	}

	@Test
	void saveProduct() {
		ProductEntity product = ProductEntity.builder()
				.sku("Nestle123")
				.title("Nestle Chocolate")
				.price(BigDecimal.valueOf(13.0))
				.quantity(4)
				.build();

		ProductEntity savedProduct = productRepository.save(product);
		System.out.println(savedProduct);
	}

	@Test
	void findProductList() {
//		List<ProductEntity> products = productRepository.findByPriceLessThan(BigDecimal.valueOf(20));
//		List<ProductEntity> products = productRepository.findByTitleContainingIgnoreCase("cad");
		List<ProductEntity> products = productRepository.findByTitleOrPrice("Kit kat", BigDecimal.valueOf(100));

		products.forEach(System.out::println);
	}

	@Test
	void findProduct() {
		ProductEntity product = productRepository
				.findByTitleAndPrice("Kit kat", BigDecimal.valueOf(20))
				.orElse(null);

		System.out.println(product);

	}

}
