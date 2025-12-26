package StoreApp.StoreApp.service;

import StoreApp.StoreApp.model.review.CreateReviewRequest;
import StoreApp.StoreApp.model.review.ReviewResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductReviewService {
    ReviewResponse createReview(Integer productId, String userId, CreateReviewRequest request);
    Page<ReviewResponse> listReviews(Integer productId, Pageable pageable);
}
