package com.bitsnadbytes.product.controller;

import com.bitsnadbytes.product.dto.CategoryDTO;
import com.bitsnadbytes.product.service.CategoryService;
import com.bitsnadbytes.product.security.JwtRequestFilter;
import com.bitsnadbytes.product.security.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
@AutoConfigureMockMvc(addFilters = false)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CategoryService categoryService;

    @MockBean
    private JwtUtil jwtUtil;

    @MockBean
    private JwtRequestFilter jwtRequestFilter;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllCategories_shouldReturnList() throws Exception {

        CategoryDTO category = new CategoryDTO();
        category.setId(1L);
        category.setName("Electronics");

        when(categoryService.getAllCategories())
                .thenReturn(List.of(category));

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Electronics"));
    }

    @Test
    void createCategory_shouldReturnCreated() throws Exception {

        CategoryDTO input = new CategoryDTO();
        input.setName("Electronics");

        CategoryDTO saved = new CategoryDTO();
        saved.setId(1L);
        saved.setName("Electronics");

        when(categoryService.createCategory(input)).thenReturn(saved);

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void getCategoryById_shouldReturnCategory() throws Exception {

        CategoryDTO category = new CategoryDTO();
        category.setId(1L);
        category.setName("Electronics");

        when(categoryService.getCategoryById(1L)).thenReturn(category);

        mockMvc.perform(get("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void deleteCategory_shouldReturnMessage() throws Exception {

        when(categoryService.deleteCategory(1L))
                .thenReturn("Category 1 has been deleted!");

        mockMvc.perform(delete("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Category 1 has been deleted!"));
    }
}