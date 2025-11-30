package com.enterprise.customermvc.repository;

import com.enterprise.customermvc.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByIsBlackFridaySaleTrue();
    
    @Query("SELECT SUM(s.totalAmount) FROM Sale s WHERE s.isBlackFridaySale = true")
    Double getTotalBlackFridaySales();
    
    @Query("SELECT COUNT(s) FROM Sale s WHERE s.isBlackFridaySale = true")
    Long getBlackFridaySaleCount();
}

