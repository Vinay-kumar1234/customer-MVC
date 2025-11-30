package com.enterprise.customermvc.repository;

import com.enterprise.customermvc.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByIsBlackFridayProductTrue();
    List<Product> findByCategory(String category);
}

