package utez.edu.mx.productos.product.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import utez.edu.mx.productos.product.dto.CreateProductRequest;
import utez.edu.mx.productos.product.dto.ProductResponse;
import utez.edu.mx.productos.product.dto.UpdateProductRequest;
import utez.edu.mx.productos.product.model.Product;
import utez.edu.mx.productos.product.repository.ProductRepository;
import utez.edu.mx.productos.shared.ApiResponse;
import utez.edu.mx.productos.shared.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public ApiResponse<ProductResponse> create(CreateProductRequest request) {
    Product product = Product.builder()
        .name(request.getName())
        .price(request.getPrice())
        .description(request.getDescription())
        .unitOfMeasure(request.getUnitOfMeasure())
        .content(request.getContent())
        .build();

    Product saved = productRepository.save(product);

    return new ApiResponse<>(
        "Producto registrado correctamente",
        toResponse(saved),
        true,
        HttpStatus.CREATED
    );
    }

    @Transactional
    public ApiResponse<ProductResponse> update(Long id, UpdateProductRequest request) {
    validateId(id);

    Product product = productRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

    product.setName(request.getName());
    product.setPrice(request.getPrice());
    product.setDescription(request.getDescription());
    product.setUnitOfMeasure(request.getUnitOfMeasure());
    product.setContent(request.getContent());

    Product updated = productRepository.save(product);

    return new ApiResponse<>(
        "Producto actualizado correctamente",
        toResponse(updated),
        true,
        HttpStatus.OK
    );
    }

    @Transactional(readOnly = true)
    public ApiResponse<ProductResponse> findById(Long id) {
    validateId(id);

    Product product = productRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

    return new ApiResponse<>(
        "Producto encontrado",
        toResponse(product),
        true,
        HttpStatus.OK
    );
    }

    @Transactional(readOnly = true)
    public ApiResponse<List<ProductResponse>> findAll() {
    List<ProductResponse> products = productRepository.findAll()
        .stream()
        .map(this::toResponse)
        .toList();

    return new ApiResponse<>(
        "Lista de productos",
        products,
        true,
        HttpStatus.OK
    );
    }

    @Transactional
    public ApiResponse<Void> delete(Long id) {
    validateId(id);

    Product product = productRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

    productRepository.delete(product);

    return new ApiResponse<>(
        "Producto eliminado correctamente",
        null,
        true,
        HttpStatus.OK
    );
    }

    private ProductResponse toResponse(Product product) {
    return ProductResponse.builder()
        .id(product.getId())
        .name(product.getName())
        .price(product.getPrice())
        .description(product.getDescription())
        .unitOfMeasure(product.getUnitOfMeasure())
        .content(product.getContent())
        .build();
    }

    private void validateId(Long id) {
    if (id == null || id <= 0) {
        throw new IllegalArgumentException("El id debe ser mayor a 0");
    }
    }
}
