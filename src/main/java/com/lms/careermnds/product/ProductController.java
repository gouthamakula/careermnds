package com.lms.careermnds.product;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@ControllerAdvice
@RequestMapping("/api/products")
public class ProductController {
    // Product related apis/endpoints

    @Autowired
    private ProductService productService;

    @GetMapping("/{productId}")
    private ResponseEntity<ProductResponseDTO> getProduct(@PathVariable Long productId) {
        ProductResponseDTO product = productService.findProductById(productId);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/")
    private List<ProductResponseDTO> getProducts(HttpServletRequest request) {
        return new ArrayList<ProductResponseDTO>();
    }

    @PostMapping
    private ResponseEntity<String> postProduct() {
        // make service layer call
        return new ResponseEntity<String>("created product successfully", HttpStatusCode.valueOf(201));
    }

}
