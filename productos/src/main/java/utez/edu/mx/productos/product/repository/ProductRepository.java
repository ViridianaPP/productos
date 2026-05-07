package utez.edu.mx.productos.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import utez.edu.mx.productos.product.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
