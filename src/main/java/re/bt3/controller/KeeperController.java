package re.bt3.controller;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bt3.dto.KeeperRequest;
import re.bt3.entity.WarehouseKeeper;
import re.bt3.service.KeeperService;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class KeeperController {

    private final KeeperService keeperService;

    @PostMapping
    public WarehouseKeeper create(
            @Valid @RequestBody KeeperRequest request
    ) {

        return keeperService.create(request);
    }
}
