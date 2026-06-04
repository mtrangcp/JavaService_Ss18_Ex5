package com.btvn.ss18ex5.service;

import com.btvn.ss18ex5.model.dto.request.ReviewRequest;
import com.btvn.ss18ex5.model.entity.Product;
import com.btvn.ss18ex5.model.entity.Review;
import com.btvn.ss18ex5.model.entity.User;
import com.btvn.ss18ex5.repository.OrderRepository;
import com.btvn.ss18ex5.repository.ProductRepository;
import com.btvn.ss18ex5.repository.ReviewRepository;
import com.btvn.ss18ex5.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public ReviewService(ReviewRepository reviewRepository, ProductRepository productRepository,
                         UserRepository userRepository, OrderRepository orderRepository) {
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    private User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = ((UserDetails) principal).getUsername();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User không tồn tại"));
    }

    public Review createReview(ReviewRequest request) {
        User user = getCurrentUser();

        // user đã hoàn thành order chứa sp chua
        boolean canReview = orderRepository.hasPurchasedProduct(user, request.getProductId());
        if (!canReview) {
            throw new RuntimeException("Bạn chỉ được đánh giá sản phẩm sau khi đã mua hàng thành công!");
        }

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }

    public List<Review> getReviewsByProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
        return reviewRepository.findByProductOrderByCreatedDateDesc(product);
    }
}