package StoreApp.StoreApp.controller;

import StoreApp.StoreApp.model.review.CreateReviewRequest;
import StoreApp.StoreApp.model.review.ReviewResponse;
import StoreApp.StoreApp.service.ProductReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products/{productId}/reviews")
public class ProductReviewController {

    @Autowired
    private ProductReviewService productReviewService;

    @PostMapping
    public ResponseEntity<?> create(@PathVariable Integer productId,
                                    @RequestBody CreateReviewRequest request) {
        try {
            ReviewResponse res = productReviewService.createReview(productId, request.getUserId(), request);
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> list(@PathVariable Integer productId, Pageable pageable) {
        try {
            Page<ReviewResponse> reviews = productReviewService.listReviews(productId, pageable);
            return ResponseEntity.ok(reviews);
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
