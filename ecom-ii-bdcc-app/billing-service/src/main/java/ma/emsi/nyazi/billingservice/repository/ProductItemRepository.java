package ma.emsi.nyazi.billingservice.repository;

import ma.emsi.nyazi.billingservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem,Long> {
}
