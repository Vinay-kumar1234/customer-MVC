package com.enterprise.customermvc.service;

import com.enterprise.customermvc.entity.*;
import com.enterprise.customermvc.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DashboardService {
    
    private final SaleRepository saleRepository;
    private final OfferRepository offerRepository;
    private final PurchaseRepository purchaseRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Sales Statistics
        Long totalSales = saleRepository.count();
        Long blackFridaySales = saleRepository.getBlackFridaySaleCount();
        Double totalSalesAmount = saleRepository.getTotalBlackFridaySales();
        
        // Offers Statistics
        Long totalOffers = offerRepository.count();
        Long blackFridayOffers = offerRepository.findByIsBlackFridayOfferTrue().size();
        
        // Purchases Statistics
        Long totalPurchases = purchaseRepository.count();
        Long blackFridayPurchases = purchaseRepository.getBlackFridayPurchaseCount();
        Double totalPurchaseAmount = purchaseRepository.getTotalBlackFridayPurchases();
        
        // Customer Statistics
        Long totalCustomers = customerRepository.count();
        
        stats.put("totalSales", totalSales != null ? totalSales : 0);
        stats.put("blackFridaySales", blackFridaySales != null ? blackFridaySales : 0);
        stats.put("totalSalesAmount", totalSalesAmount != null ? totalSalesAmount : 0.0);
        stats.put("totalOffers", totalOffers);
        stats.put("blackFridayOffers", blackFridayOffers);
        stats.put("totalPurchases", totalPurchases);
        stats.put("blackFridayPurchases", blackFridayPurchases != null ? blackFridayPurchases : 0);
        stats.put("totalPurchaseAmount", totalPurchaseAmount != null ? totalPurchaseAmount : 0.0);
        stats.put("totalCustomers", totalCustomers);
        
        return stats;
    }
    
    public List<Map<String, Object>> getTopPurchases(int limit) {
        return purchaseRepository.findTopPurchases().stream()
                .limit(limit)
                .map(purchase -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", purchase.getId());
                    map.put("customerName", purchase.getCustomer().getFirstName() + " " + purchase.getCustomer().getLastName());
                    map.put("productName", purchase.getProduct().getName());
                    map.put("amount", purchase.getTotalAmount());
                    map.put("quantity", purchase.getQuantity());
                    map.put("date", purchase.getPurchaseDate());
                    return map;
                })
                .collect(Collectors.toList());
    }
    
    public List<Map<String, Object>> getTopBlackFridayProducts() {
        return purchaseRepository.getTopBlackFridayProducts().stream()
                .map(result -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("productName", result[0]);
                    map.put("totalAmount", result[1]);
                    return map;
                })
                .collect(Collectors.toList());
    }
    
    public List<Sale> getAllBlackFridaySales() {
        return saleRepository.findByIsBlackFridaySaleTrue();
    }
    
    public List<Offer> getAllBlackFridayOffers() {
        return offerRepository.findByIsBlackFridayOfferTrue();
    }
    
    public Map<String, Long> getSalesByCategory() {
        List<Sale> sales = saleRepository.findAll();
        return sales.stream()
                .collect(Collectors.groupingBy(
                        sale -> sale.getTitle(),
                        Collectors.counting()
                ));
    }
}

