package session10_bai3.ptit_cntt1_it211_session10_bai3.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Product;
import session10_bai3.ptit_cntt1_it211_session10_bai3.service.InventoryService;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importProduct(
            @RequestParam String sku,
            @RequestParam Long quantity,
            @RequestParam Long keeperId
    ) {
        return inventoryService.importProduct(sku, quantity, keeperId);
    }

    @PostMapping("/export")
    public String exportProduct(
            @RequestParam String sku,
            @RequestParam Long quantity,
            @RequestParam Long keeperId
    ) {
        return inventoryService.exportProduct(sku, quantity, keeperId);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {
        return inventoryService.getLowStockProducts();
    }
}