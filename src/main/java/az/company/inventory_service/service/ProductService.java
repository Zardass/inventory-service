package az.company.inventory_service.service;

import az.company.inventory_service.dao.repository.ProductRepository;
import az.company.inventory_service.exception.InsufficientStockException;
import az.company.inventory_service.exception.NotFoundException;
import az.company.inventory_service.mapper.ProductMapper;
import az.company.inventory_service.model.enums.ErrorMessage;
import az.company.inventory_service.model.response.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static az.company.inventory_service.model.enums.ErrorMessage.*;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponse getById(Long id) {
        var entity = productRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Product not found"));
        return productMapper.toResponse(entity);
    }

    public void reduceQuantity(Long id, int quantity) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(PRODUCT_NOT_FOUND.name()));

        if(product.getQuantity() < quantity) {
            throw new InsufficientStockException(INSUFFICIENT_QUANTITY.name());
        }
        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);
    }

}
