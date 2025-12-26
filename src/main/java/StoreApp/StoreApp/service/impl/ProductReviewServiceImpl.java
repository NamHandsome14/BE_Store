package StoreApp.StoreApp.service.impl;

import StoreApp.StoreApp.entity.Product;
import StoreApp.StoreApp.entity.ProductReview;
import StoreApp.StoreApp.entity.User;
import StoreApp.StoreApp.model.review.CreateReviewRequest;
import StoreApp.StoreApp.model.review.ReviewResponse;
import StoreApp.StoreApp.repository.ProductRepository;
import StoreApp.StoreApp.repository.ProductReviewRepository;
import StoreApp.StoreApp.repository.UserRepository;
import StoreApp.StoreApp.service.ProductReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class ProductReviewServiceImpl implements ProductReviewService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductReviewRepository productReviewRepository;

    private ReviewResponse toResponse(ProductReview r) {
        ReviewResponse res = new ReviewResponse();
        res.setId(r.getId());
        res.setUserId(r.getUser().getId());
        res.setUserEmail(r.getUser().getEmail());
        res.setRating(r.getRating());
        res.setComment(r.getComment());
        res.setCreatedAt(r.getCreatedAt());
        return res;
    }

    @Override
    @Transactional
    public ReviewResponse createReview(Integer productId, String userId, CreateReviewRequest request) {
        if (request.getRating() == null || request.getRating() < 1 || request.getRating() > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        if (productReviewRepository.findByProductAndUser(product, user).isPresent()) {
            throw new IllegalStateException("User already reviewed this product");
        }

        ProductReview review = new ProductReview();
        review.setProduct(product);
        review.setUser(user);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        productReviewRepository.save(review);

        Integer count = product.getRatingCount() == null ? 0 : product.getRatingCount();
        Double avg = product.getRatingAvg() == null ? 0.0 : product.getRatingAvg();
        double newAvg = ((avg * count) + request.getRating()) / (count + 1);
        product.setRatingCount(count + 1);
        product.setRatingAvg(newAvg);
        productRepository.save(product);

        return toResponse(review);
    }

    @Override
    public Page<ReviewResponse> listReviews(Integer productId, Pageable pageable) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));
        return productReviewRepository.findByProduct(product, pageable).map(this::toResponse);
    }
}
