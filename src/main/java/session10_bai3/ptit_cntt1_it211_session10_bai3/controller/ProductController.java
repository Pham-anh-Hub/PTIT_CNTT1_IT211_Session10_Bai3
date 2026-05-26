package session10_bai3.ptit_cntt1_it211_session10_bai3.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Product;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public Product createProduct(
            @RequestBody Product product
    ) {

        return productRepository.save(product);
    }
}