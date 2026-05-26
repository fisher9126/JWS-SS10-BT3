package re.bt3.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import re.bt3.dto.InventoryRequest;
import re.bt3.entity.Product;
import re.bt3.repository.ProductRepository;
import re.bt3.repository.WarehouseKeeperRepository;
import re.bt3.service.InventoryService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;

    private final WarehouseKeeperRepository keeperRepository;

    @Override
    public String importProduct(InventoryRequest request) {

        try {

            keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy nhân viên kho: keeperId={}",
                                request.getKeeperId()
                        );

                        return new RuntimeException(
                                "Không tìm thấy nhân viên kho"
                        );
                    });

            Product product = productRepository.findBySku(
                    request.getSku()
            ).orElseThrow(() -> {

                log.warn(
                        "Không tìm thấy SKU={}",
                        request.getSku()
                );

                return new RuntimeException(
                        "Không tìm thấy sản phẩm"
                );
            });

            productRepository.importProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Nhập kho thành công: sku={}, quantity={}",
                    request.getSku(),
                    request.getQuantity()
            );

            return "Nhập kho thành công";

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi nhập kho",
                    e
            );

            throw e;
        }
    }

    @Override
    public String exportProduct(InventoryRequest request) {

        try {

            keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy nhân viên kho: keeperId={}",
                                request.getKeeperId()
                        );

                        return new RuntimeException(
                                "Không tìm thấy nhân viên kho"
                        );
                    });

            Product product = productRepository.findBySku(
                    request.getSku()
            ).orElseThrow(() -> {

                log.warn(
                        "Không tìm thấy SKU={}",
                        request.getSku()
                );

                return new RuntimeException(
                        "Không tìm thấy sản phẩm"
                );
            });

            if (product.getQuantity() < request.getQuantity()) {

                log.warn(
                        "Xuất kho vượt tồn kho: current={}, request={}",
                        product.getQuantity(),
                        request.getQuantity()
                );

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Xuất kho thành công: sku={}, quantity={}",
                    request.getSku(),
                    request.getQuantity()
            );

            return "Xuất kho thành công";

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi xuất kho",
                    e
            );

            throw e;
        }
    }

    @Override
    public List<Product> lowStock() {

        return productRepository.findByQuantityLessThan(5L);
    }
}
