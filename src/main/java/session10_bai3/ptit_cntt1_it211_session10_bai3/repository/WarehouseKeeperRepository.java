package session10_bai3.ptit_cntt1_it211_session10_bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.WarehouseKeeper;

@Repository
public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
}