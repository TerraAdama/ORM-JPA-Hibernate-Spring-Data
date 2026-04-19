package org.terra.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.terra.productmanagement.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
