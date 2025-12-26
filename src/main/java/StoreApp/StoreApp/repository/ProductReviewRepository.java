package StoreApp.StoreApp.repository;

import StoreApp.StoreApp.entity.ProductReview;
import StoreApp.StoreApp.entity.Product;
import StoreApp.StoreApp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {
    Page<ProductReview> findByProduct(Product product, Pageable pageable);
    Optional<ProductReview> findByProductAndUser(Product product, User user);
    long countByProduct(Product product);
}
