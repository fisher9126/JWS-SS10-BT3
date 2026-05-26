package re.bt3.service;


import re.bt3.dto.KeeperRequest;
import re.bt3.entity.WarehouseKeeper;

public interface KeeperService {

    WarehouseKeeper create(KeeperRequest request);
}
