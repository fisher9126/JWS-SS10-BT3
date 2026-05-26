package re.bt3.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import re.bt3.dto.ProductRequest;
import re.bt3.entity.Product;
import re.bt3.repository.ProductRepository;
import re.bt3.service.ProductService;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product create(ProductRequest request) {

        try {

            Product product = Product.builder()
                    .name(request.getName())
                    .quantity(request.getQuantity())
                    .sku(request.getSku())
                    .build();

            Product saved =
                    productRepository.save(product);

            log.info(
                    "Tạo sản phẩm thành công: sku={}",
                    saved.getSku()
            );

            return saved;

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi tạo sản phẩm",
                    e
            );

            throw e;
        }
    }
}
