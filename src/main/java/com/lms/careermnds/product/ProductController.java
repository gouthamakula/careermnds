package com.lms.careermnds.product;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    // Product related apis/endpoints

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
