package com.enterprise.customermvc.repository;

import com.enterprise.customermvc.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByIsBlackFridayPurchaseTrue();
    
    @Query("SELECT SUM(p.totalAmount) FROM Purchase p WHERE p.isBlackFridayPurchase = true")
    Double getTotalBlackFridayPurchases();
    
    @Query("SELECT COUNT(p) FROM Purchase p WHERE p.isBlackFridayPurchase = true")
    Long getBlackFridayPurchaseCount();
    
    @Query("SELECT p FROM Purchase p ORDER BY p.totalAmount DESC")
    List<Purchase> findTopPurchases();
    
    @Query("SELECT p.product.name, SUM(p.totalAmount) as total FROM Purchase p " +
           "WHERE p.isBlackFridayPurchase = true GROUP BY p.product.id, p.product.name ORDER BY total DESC")
    List<Object[]> getTopBlackFridayProducts();
}

