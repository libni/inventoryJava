package com.example.inventory.service;

import com.example.inventory.model.Category;
import com.example.inventory.model.Product;
import com.example.inventory.model.Supplier;
import com.example.inventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;
    private Category category;
    private Supplier supplier;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        category = new Category("Electronics", "Electronic devices");
        category.setId(1L);

        supplier = new Supplier("Apple Inc.", "contact@apple.com");
        supplier.setId(1L);

        product = new Product("iPhone 13", "Latest iPhone model",
                BigDecimal.valueOf(999.99), 50, category, supplier);
        product.setId(1L);
    }

    @Test
    void getAllProducts_ShouldReturnAllProducts() {
        // Given
        List<Product> products = Arrays.asList(product);
        when(productRepository.findAll()).thenReturn(products);

        // When
        List<Product> result = productService.getAllProducts();

        // Then
        assertEquals(1, result.size());
        assertEquals(product.getName(), result.get(0).getName());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void getProductById_ShouldReturnProduct_WhenExists() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        // When
        Optional<Product> result = productService.getProductById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals(product.getName(), result.get().getName());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void getProductById_ShouldReturnEmpty_WhenNotExists() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        Optional<Product> result = productService.getProductById(1L);

        // Then
        assertFalse(result.isPresent());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void createProduct_ShouldReturnSavedProduct() {
        // Given
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // When
        Product result = productService.createProduct(product);

        // Then
        assertNotNull(result);
        assertEquals(product.getName(), result.getName());
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void updateProduct_ShouldReturnUpdatedProduct_WhenExists() {
        // Given
        Product updatedProduct = new Product("iPhone 14", "Newer iPhone model",
                BigDecimal.valueOf(1099.99), 30, category, supplier);
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        // When
        Product result = productService.updateProduct(1L, updatedProduct);

        // Then
        assertNotNull(result);
        assertEquals("iPhone 14", result.getName());
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void updateProduct_ShouldReturnNull_WhenNotExists() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        Product result = productService.updateProduct(1L, product);

        // Then
        assertNull(result);
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    void deleteProduct_ShouldCallRepositoryDelete() {
        // When
        productService.deleteProduct(1L);

        // Then
        verify(productRepository, times(1)).deleteById(1L);
    }

    @Test
    void searchProductsByName_ShouldReturnMatchingProducts() {
        // Given
        List<Product> products = Arrays.asList(product);
        when(productRepository.findByNameContainingIgnoreCase("iPhone")).thenReturn(products);

        // When
        List<Product> result = productService.searchProductsByName("iPhone");

        // Then
        assertEquals(1, result.size());
        assertEquals(product.getName(), result.get(0).getName());
        verify(productRepository, times(1)).findByNameContainingIgnoreCase("iPhone");
    }

    @Test
    void getLowStockProducts_ShouldReturnProductsBelowThreshold() {
        // Given
        Product lowStockProduct = new Product("Low Stock Item", "Description",
                BigDecimal.valueOf(10.00), 5, category, supplier);
        List<Product> lowStockProducts = Arrays.asList(lowStockProduct);
        when(productRepository.findByStockQuantityLessThan(10)).thenReturn(lowStockProducts);

        // When
        List<Product> result = productService.getLowStockProducts(10);

        // Then
        assertEquals(1, result.size());
        assertEquals(5, result.get(0).getStockQuantity());
        verify(productRepository, times(1)).findByStockQuantityLessThan(10);
    }
}