package com.btvn.ss18ex5.repository;

import com.btvn.ss18ex5.model.entity.Product;
import com.btvn.ss18ex5.model.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductOrderByCreatedDateDesc(Product product);
}
