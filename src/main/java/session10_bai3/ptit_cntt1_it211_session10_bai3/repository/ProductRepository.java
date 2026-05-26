package session10_bai3.ptit_cntt1_it211_session10_bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Product;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository
        extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    // IMPORT
    @Modifying
    @Transactional
    @Query("""
        update Product p set p.quantity = p.quantity + :quantity  where p.sku = :sku
    """)
    int importProduct(
            @Param("sku") String sku,
            @Param("quantity") Long quantity
    );

    // EXPORT
    @Modifying
    @Transactional
    @Query("""
        update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku
    """)
    int exportProduct(
            @Param("sku") String sku,
            @Param("quantity") Long quantity
    );
}