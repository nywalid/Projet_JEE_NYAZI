package ma.emsi.nyazi.billingservice.repository;

import ma.emsi.nyazi.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill,Long> {
}
