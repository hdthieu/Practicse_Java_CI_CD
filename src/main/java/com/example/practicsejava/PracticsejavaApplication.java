package com.example.practicsejava;

import java.util.List;
import java.util.Map;
import java.util.Locale.Category;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
// import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Bean;

import com.example.practicsejava.entities.Products;
import com.example.practicsejava.service.ProductService;

// Tắt JPA & DataSource vì chúng ta đang dùng dữ liệu giả (không cần database)
@SpringBootApplication()
public class PracticsejavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(PracticsejavaApplication.class, args);
	}

	// // CommandLineRunner sẽ chạy ngay sau khi Spring Boot khởi động xong
	// @Bean
	// public CommandLineRunner run(ProductService productService) {
	// return args -> {
	// System.out.println("========================================");
	// System.out.println(" KET QUA: SAN PHAM THEO DANH MUC");
	// System.out.println("========================================");

	// // Map<String, List<Products>> result =
	// // productService.getExpensiveProductsAndCategory();

	// // result.forEach((category, products) -> {
	// // System.out.println("\n📦 Danh mục: " + category);
	// // products.forEach(p -> System.out.println(" - " + p.getName() + " | " +
	// // p.getDescription()
	// // + " | Giá: $" + p.getPrice() + " | SL: " + p.getQuantity()));
	// // });
	// Map<String, List<Products>> result2 =
	// productService.getProductsLessThan100();
	// result2.forEach((category, products) -> {
	// System.out.println("\n Danh muc: " + category);
	// products.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

	// });
	// System.out.println("\n========================================");
	// };
	// }
}
