package com.re.resession15homework03.repository;

import com.re.resession15homework03.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
