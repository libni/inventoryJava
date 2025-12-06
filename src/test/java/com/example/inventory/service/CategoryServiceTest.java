package com.example.inventory.service;

import com.example.inventory.model.Category;
import com.example.inventory.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    private Category category;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        category = new Category("Electronics", "Electronic devices");
        category.setId(1L);
    }

    @Test
    void getAllCategories_ShouldReturnAllCategories() {
        // Given
        List<Category> categories = Arrays.asList(category);
        when(categoryRepository.findAll()).thenReturn(categories);

        // When
        List<Category> result = categoryService.getAllCategories();

        // Then
        assertEquals(1, result.size());
        assertEquals(category.getName(), result.get(0).getName());
        verify(categoryRepository, times(1)).findAll();
    }

    @Test
    void getCategoryById_ShouldReturnCategory_WhenExists() {
        // Given
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        // When
        Optional<Category> result = categoryService.getCategoryById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals(category.getName(), result.get().getName());
        verify(categoryRepository, times(1)).findById(1L);
    }

    @Test
    void createCategory_ShouldReturnSavedCategory() {
        // Given
        when(categoryRepository.save(any(Category.class))).thenReturn(category);

        // When
        Category result = categoryService.createCategory(category);

        // Then
        assertNotNull(result);
        assertEquals(category.getName(), result.getName());
        verify(categoryRepository, times(1)).save(category);
    }

    @Test
    void updateCategory_ShouldReturnUpdatedCategory_WhenExists() {
        // Given
        Category updatedCategory = new Category("Updated Electronics", "Updated description");
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryRepository.save(any(Category.class))).thenReturn(updatedCategory);

        // When
        Category result = categoryService.updateCategory(1L, updatedCategory);

        // Then
        assertNotNull(result);
        assertEquals("Updated Electronics", result.getName());
        verify(categoryRepository, times(1)).findById(1L);
        verify(categoryRepository, times(1)).save(any(Category.class));
    }

    @Test
    void updateCategory_ShouldReturnNull_WhenNotExists() {
        // Given
        when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        Category result = categoryService.updateCategory(1L, category);

        // Then
        assertNull(result);
        verify(categoryRepository, times(1)).findById(1L);
        verify(categoryRepository, never()).save(any(Category.class));
    }

    @Test
    void deleteCategory_ShouldCallRepositoryDelete() {
        // When
        categoryService.deleteCategory(1L);

        // Then
        verify(categoryRepository, times(1)).deleteById(1L);
    }
}