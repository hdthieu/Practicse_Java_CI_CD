package com.example.practicsejava.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.practicsejava.entities.Category;
import com.example.practicsejava.entities.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {
    // Tìm sản phẩm theo đối tượng Category
    List<Products> findByCategory(Category category);

    // Tự động sinh query: Tìm sản phẩm có giá nhỏ hơn mức giá truyền vào
    List<Products> findByPriceLessThan(Double price);

    // Tự động sinh query: Tìm sản phẩm có giá lớn hơn mức giá truyền vào
    List<Products> findByPriceGreaterThan(Double price);
}
