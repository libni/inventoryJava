package com.example.inventory;

import com.example.inventory.model.Category;
import com.example.inventory.model.Product;
import com.example.inventory.model.Supplier;
import com.example.inventory.model.User;
import com.example.inventory.repository.UserRepository;
import com.example.inventory.service.CategoryService;
import com.example.inventory.service.ProductService;
import com.example.inventory.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User("admin", passwordEncoder.encode("admin123"), "admin@inventory.com");
            Set<String> adminRoles = new HashSet<>();
            adminRoles.add("ADMIN");
            adminRoles.add("USER");
            admin.setRoles(adminRoles);
            userRepository.save(admin);
            System.out.println("Default admin user created: admin/admin123");
        }

        // Create categories
        Category electronics = categoryService.createCategory(new Category("Electronics", "Electronic devices"));
        Category clothing = categoryService.createCategory(new Category("Clothing", "Apparel and accessories"));

        // Create suppliers
        Supplier apple = supplierService.createSupplier(new Supplier("Apple Inc.", "contact@apple.com"));
        Supplier samsung = supplierService.createSupplier(new Supplier("Samsung", "contact@samsung.com"));
        Supplier nike = supplierService.createSupplier(new Supplier("Nike", "contact@nike.com"));

        // Create products
        productService.createProduct(new Product("iPhone 13", "Latest iPhone model", BigDecimal.valueOf(999.99), 50, electronics, apple));
        productService.createProduct(new Product("Galaxy S22", "Samsung flagship phone", BigDecimal.valueOf(799.99), 30, electronics, samsung));
        productService.createProduct(new Product("AirPods", "Wireless earbuds", BigDecimal.valueOf(199.99), 100, electronics, apple));
        productService.createProduct(new Product("Nike Air Max", "Running shoes", BigDecimal.valueOf(129.99), 20, clothing, nike));
        productService.createProduct(new Product("Samsung TV", "4K Smart TV", BigDecimal.valueOf(599.99), 15, electronics, samsung));

        System.out.println("Sample data loaded successfully!");
    }
}