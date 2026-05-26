package re.bt3.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bt3.dto.ProductRequest;
import re.bt3.entity.Product;
import re.bt3.service.ProductService;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product create(
            @Valid @RequestBody ProductRequest request
    ) {

        return productService.create(request);
    }
}
