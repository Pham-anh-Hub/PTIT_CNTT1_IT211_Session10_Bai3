package session10_bai3.ptit_cntt1_it211_session10_bai3.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Product;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.ProductRepository;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.WarehouseKeeperRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    // IMPORT
    public String importProduct(
            String sku,
            Long quantity,
            Long keeperId
    ) {

        Product product = productRepository.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy SKU"));

        keeperRepository.findById(keeperId).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy nhân viên kho"));

        productRepository.importProduct(sku, quantity);

        return "Nhập kho thành công";
    }

    // EXPORT
    public String exportProduct(String sku, Long quantity, Long keeperId) {

        Product product = productRepository.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy SKU"));

        keeperRepository.findById(keeperId).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy nhân viên kho"));

        // BẪY DỮ LIỆU
        if (quantity > product.getQuantity()) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        // giả lập hàm chậm
        try {
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        productRepository.exportProduct(sku, quantity);

        return "Xuất kho thành công";
    }

    // LOW STOCK
    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThan(5L);
    }
}