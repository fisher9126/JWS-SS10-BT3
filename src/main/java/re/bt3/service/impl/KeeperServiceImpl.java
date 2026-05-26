package re.bt3.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import re.bt3.dto.KeeperRequest;
import re.bt3.entity.WarehouseKeeper;
import re.bt3.repository.WarehouseKeeperRepository;
import re.bt3.service.KeeperService;

@Service
@RequiredArgsConstructor
@Slf4j
public class KeeperServiceImpl implements KeeperService {

    private final WarehouseKeeperRepository keeperRepository;

    @Override
    public WarehouseKeeper create(KeeperRequest request) {

        try {

            WarehouseKeeper keeper =
                    WarehouseKeeper.builder()
                            .fullName(request.getFullName())
                            .staffCode(request.getStaffCode())
                            .build();

            WarehouseKeeper saved =
                    keeperRepository.save(keeper);

            log.info(
                    "Tạo nhân viên kho thành công: staffCode={}",
                    saved.getStaffCode()
            );

            return saved;

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi tạo nhân viên kho",
                    e
            );

            throw e;
        }
    }
}
