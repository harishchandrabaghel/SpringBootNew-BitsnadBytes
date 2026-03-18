package com.bitsnadbytes.product.service;

import com.bitsnadbytes.product.dto.ProductDTO;
import com.bitsnadbytes.product.entity.Category;
import com.bitsnadbytes.product.entity.Product;
import com.bitsnadbytes.product.exception.CategoryNotFoundException;
import com.bitsnadbytes.product.mapper.ProductMapper;
import com.bitsnadbytes.product.repository.CategoryRepository;
import com.bitsnadbytes.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

 public ProductDTO createProduct(ProductDTO productDTO){
   Category category = categoryRepository.findById(productDTO.getCategoryId())
             .orElseThrow(()-> new CategoryNotFoundException("Category id: "
                     + productDTO.getCategoryId() + " not found! "));

   // DTO -> entity
    Product product = ProductMapper.toProductEntity(productDTO, category);
   product = productRepository.save(product);
   // Entity -> DTO
    return ProductMapper.toProductDTO(product);
 }
// get all product
 public List<ProductDTO> getAllProducts(){
     return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
 }
// get product by id
 public ProductDTO getProductById(Long id){
    Product product = productRepository.findById(id)
            .orElseThrow(()-> new RuntimeException("Product not found:"));
     return    ProductMapper.toProductDTO(product);
 }

 // update product
    public ProductDTO updateProduct(Long id, ProductDTO productDTO){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found:"));
      Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()-> new RuntimeException("Category not found:"));
      product.setName(productDTO.getName());
      product.setDescription(productDTO.getDescription());
      product.setPrice(productDTO.getPrice());
      product.setCategory(category);
      productRepository.save(product);
      return ProductMapper.toProductDTO(product);

    }

    public String deleteProduct(Long id){
            productRepository.deleteById(id);
            return "Product"+ id + " has been delete!";
    }

}
