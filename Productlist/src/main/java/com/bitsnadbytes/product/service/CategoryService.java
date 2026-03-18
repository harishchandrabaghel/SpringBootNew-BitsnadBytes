package com.bitsnadbytes.product.service;

import com.bitsnadbytes.product.dto.CategoryDTO;
import com.bitsnadbytes.product.entity.Category;
import com.bitsnadbytes.product.exception.CategoryAlreadyExistsException;
import com.bitsnadbytes.product.mapper.CategoryMapper;
import com.bitsnadbytes.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
       Optional<Category> optionalCategory = categoryRepository.findByName(categoryDTO.getName());
       if (optionalCategory.isPresent()){
         throw new CategoryAlreadyExistsException("Category"
                 + categoryDTO.getName() +" already exists!");
       }
      Category category = CategoryMapper.toCategoryEntity(categoryDTO);
      category = categoryRepository.save(category);
           return CategoryMapper.toCategoryDTO(category);
    }
    // get all categories
    public List<CategoryDTO> getAllCategories(){
      return  categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();
    }
    // get category by id
    public CategoryDTO getCategoryById(Long id){
        Category category = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category not found"));
      return   CategoryMapper.toCategoryDTO(category);

    }
    // delete category
    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category"+ id + "has been deleted!";
    }
}
