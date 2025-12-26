package StoreApp.StoreApp.model.review;

import lombok.Data;

@Data
public class CreateReviewRequest {
    private String userId;
    private Integer rating;
    private String comment;
}
