package com.bitsnadbytes.product.service;

import com.bitsnadbytes.product.dto.CategoryDTO;
import com.bitsnadbytes.product.entity.Category;
import com.bitsnadbytes.product.exception.CategoryAlreadyExistsException;
import com.bitsnadbytes.product.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    private Category category;
    private CategoryDTO categoryDTO;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1L);
        category.setName("test");

        categoryDTO = new CategoryDTO();
        categoryDTO.setId(1L);
        categoryDTO.setName("test");
    }

    // ✅ 1. CREATE CATEGORY (SUCCESS)
    @Test
    void createCategory_categoryShouldBeCreated() {

        when(categoryRepository.findByName("test"))
                .thenReturn(Optional.empty());

        when(categoryRepository.save(any(Category.class)))
                .thenReturn(category);

        CategoryDTO savedCategory = categoryService.createCategory(categoryDTO);

        assertNotNull(savedCategory);
        assertEquals("test", savedCategory.getName());

        verify(categoryRepository).save(any(Category.class));
    }

    // ❌ 2. CREATE CATEGORY (DUPLICATE)
    @Test
    void createCategory_shouldThrowException_whenCategoryExists() {

        when(categoryRepository.findByName("test"))
                .thenReturn(Optional.of(category));

        assertThrows(CategoryAlreadyExistsException.class,
                () -> categoryService.createCategory(categoryDTO));

        verify(categoryRepository, never()).save(any());
    }

    // ✅ 3. GET ALL CATEGORIES
    @Test
    void getAllCategories_shouldReturnList() {

        when(categoryRepository.findAll())
                .thenReturn(List.of(category));

        List<CategoryDTO> result = categoryService.getAllCategories();

        assertEquals(1, result.size());
        assertEquals("test", result.get(0).getName());
    }

    // ✅ 4. GET CATEGORY BY ID (FOUND)
    @Test
    void getCategoryById_shouldReturnCategory() {

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        CategoryDTO result = categoryService.getCategoryById(1L);

        assertNotNull(result);
        assertEquals("test", result.getName());
    }

    // ❌ 5. GET CATEGORY BY ID (NOT FOUND)
    @Test
    void getCategoryById_shouldThrowException_whenNotFound() {

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> categoryService.getCategoryById(1L));
    }

    // ✅ 6. DELETE CATEGORY
    @Test
    void deleteCategory_shouldDeleteSuccessfully() {

        doNothing().when(categoryRepository).deleteById(1L);

        String result = categoryService.deleteCategory(1L);

        assertEquals("Category1has been deleted!", result);

        verify(categoryRepository).deleteById(1L);
    }
}