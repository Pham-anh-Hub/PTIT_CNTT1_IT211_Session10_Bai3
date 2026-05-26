package session10_bai3.ptit_cntt1_it211_session10_bai3.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.WarehouseKeeper;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.WarehouseKeeperRepository;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class KeeperController {

    private final WarehouseKeeperRepository keeperRepository;

    @PostMapping
    public WarehouseKeeper createKeeper(
            @RequestBody WarehouseKeeper keeper
    ) {

        return keeperRepository.save(keeper);
    }
}