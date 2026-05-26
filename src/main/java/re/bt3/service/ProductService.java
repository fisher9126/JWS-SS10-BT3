package re.bt3.service;


import re.bt3.dto.ProductRequest;
import re.bt3.entity.Product;

public interface ProductService {

    Product create(ProductRequest request);
}