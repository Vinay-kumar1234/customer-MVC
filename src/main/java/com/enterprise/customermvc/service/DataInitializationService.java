package com.enterprise.customermvc.service;

import com.enterprise.customermvc.entity.*;
import com.enterprise.customermvc.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializationService implements CommandLineRunner {
    
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;
    private final OfferRepository offerRepository;
    private final PurchaseRepository purchaseRepository;
    
    @Override
    public void run(String... args) {
        if (customerRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create Customers
        List<Customer> customers = Arrays.asList(
            new Customer(null, "John", "Doe", "john.doe@email.com", "555-0101", "123 Main St", null, null),
            new Customer(null, "Jane", "Smith", "jane.smith@email.com", "555-0102", "456 Oak Ave", null, null),
            new Customer(null, "Bob", "Johnson", "bob.johnson@email.com", "555-0103", "789 Pine Rd", null, null),
            new Customer(null, "Alice", "Williams", "alice.williams@email.com", "555-0104", "321 Elm St", null, null),
            new Customer(null, "Charlie", "Brown", "charlie.brown@email.com", "555-0105", "654 Maple Dr", null, null)
        );
        customerRepository.saveAll(customers);
        
        // Create Products
        List<Product> products = Arrays.asList(
            new Product(null, "Smartphone Pro Max", "Latest flagship smartphone with advanced features", 
                       new BigDecimal("899.99"), new BigDecimal("1199.99"), "Electronics", 
                       "https://via.placeholder.com/300x300?text=Smartphone", 50, true, null),
            new Product(null, "4K Ultra HD TV", "65-inch 4K Smart TV with HDR", 
                       new BigDecimal("1299.99"), new BigDecimal("1999.99"), "Electronics", 
                       "https://via.placeholder.com/300x300?text=TV", 30, true, null),
            new Product(null, "Wireless Headphones", "Premium noise-cancelling headphones", 
                       new BigDecimal("199.99"), new BigDecimal("349.99"), "Electronics", 
                       "https://via.placeholder.com/300x300?text=Headphones", 100, true, null),
            new Product(null, "Laptop Gaming", "High-performance gaming laptop", 
                       new BigDecimal("1499.99"), new BigDecimal("2199.99"), "Computers", 
                       "https://via.placeholder.com/300x300?text=Laptop", 25, true, null),
            new Product(null, "Smart Watch", "Fitness tracking smartwatch", 
                       new BigDecimal("249.99"), new BigDecimal("399.99"), "Wearables", 
                       "https://via.placeholder.com/300x300?text=Watch", 75, true, null),
            new Product(null, "Tablet Pro", "10-inch professional tablet", 
                       new BigDecimal("599.99"), new BigDecimal("899.99"), "Electronics", 
                       "https://via.placeholder.com/300x300?text=Tablet", 40, true, null)
        );
        productRepository.saveAll(products);
        
        // Create Black Friday Offers
        List<Offer> offers = Arrays.asList(
            new Offer(null, "Black Friday Mega Sale", "Up to 50% off on all electronics", 
                     new BigDecimal("50.00"), "BF2024", LocalDateTime.now().minusDays(1), 
                     LocalDateTime.now().plusDays(7), true, true),
            new Offer(null, "Flash Sale - Electronics", "Limited time 40% discount", 
                     new BigDecimal("40.00"), "FLASH40", LocalDateTime.now(), 
                     LocalDateTime.now().plusDays(3), true, true),
            new Offer(null, "Early Bird Special", "25% off for first 100 customers", 
                     new BigDecimal("25.00"), "EARLY25", LocalDateTime.now().minusDays(2), 
                     LocalDateTime.now().plusDays(5), true, true),
            new Offer(null, "Weekend Special", "30% off on all purchases", 
                     new BigDecimal("30.00"), "WEEKEND30", LocalDateTime.now(), 
                     LocalDateTime.now().plusDays(2), true, true)
        );
        offerRepository.saveAll(offers);
        
        // Create Sales
        List<Sale> sales = Arrays.asList(
            new Sale(null, "Black Friday Electronics Sale", "Massive discounts on electronics", 
                    new BigDecimal("45000.00"), 50, LocalDateTime.now().minusHours(2), true),
            new Sale(null, "Black Friday Computer Sale", "Best deals on computers", 
                    new BigDecimal("32000.00"), 20, LocalDateTime.now().minusHours(1), true),
            new Sale(null, "Black Friday Wearables Sale", "Smart devices at great prices", 
                    new BigDecimal("18000.00"), 60, LocalDateTime.now().minusMinutes(30), true)
        );
        saleRepository.saveAll(sales);
        
        // Create Purchases
        List<Purchase> purchases = Arrays.asList(
            new Purchase(null, customers.get(0), products.get(0), new BigDecimal("899.99"), 2, 
                        new BigDecimal("1799.98"), LocalDateTime.now().minusHours(3), true),
            new Purchase(null, customers.get(1), products.get(1), new BigDecimal("1299.99"), 1, 
                        new BigDecimal("1299.99"), LocalDateTime.now().minusHours(2), true),
            new Purchase(null, customers.get(2), products.get(2), new BigDecimal("199.99"), 3, 
                        new BigDecimal("599.97"), LocalDateTime.now().minusHours(1), true),
            new Purchase(null, customers.get(0), products.get(3), new BigDecimal("1499.99"), 1, 
                        new BigDecimal("1499.99"), LocalDateTime.now().minusMinutes(45), true),
            new Purchase(null, customers.get(3), products.get(0), new BigDecimal("899.99"), 1, 
                        new BigDecimal("899.99"), LocalDateTime.now().minusMinutes(30), true),
            new Purchase(null, customers.get(4), products.get(4), new BigDecimal("249.99"), 2, 
                        new BigDecimal("499.98"), LocalDateTime.now().minusMinutes(15), true),
            new Purchase(null, customers.get(1), products.get(5), new BigDecimal("599.99"), 1, 
                        new BigDecimal("599.99"), LocalDateTime.now().minusMinutes(10), true),
            new Purchase(null, customers.get(2), products.get(1), new BigDecimal("1299.99"), 1, 
                        new BigDecimal("1299.99"), LocalDateTime.now().minusMinutes(5), true)
        );
        purchaseRepository.saveAll(purchases);
    }
}

