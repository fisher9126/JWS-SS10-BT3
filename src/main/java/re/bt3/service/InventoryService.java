package re.bt3.service;



import re.bt3.dto.InventoryRequest;
import re.bt3.entity.Product;

import java.util.List;

public interface InventoryService {

    String importProduct(InventoryRequest request);

    String exportProduct(InventoryRequest request);

    List<Product> lowStock();
}
