package re.bt3.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.bt3.entity.WarehouseKeeper;

public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}
