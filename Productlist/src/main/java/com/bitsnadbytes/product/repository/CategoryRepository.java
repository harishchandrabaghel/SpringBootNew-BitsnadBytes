package com.bitsnadbytes.product.repository;

import com.bitsnadbytes.product.entity.Category;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

   Optional<Category> findByName(String CategoryName);
   void deleteByName(String categoryName);

}
