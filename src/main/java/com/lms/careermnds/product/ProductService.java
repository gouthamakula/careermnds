package com.lms.careermnds.product;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductResponseDTO findProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow();

        return new ProductResponseDTO(
                product.getCreatedBy(),
                product.getTitle(),
                product.getDescription()
        );
    }
}
