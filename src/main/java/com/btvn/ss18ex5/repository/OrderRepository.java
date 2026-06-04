package com.btvn.ss18ex5.repository;

import com.btvn.ss18ex5.model.entity.Order;
import com.btvn.ss18ex5.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedDateDesc(User user);

    @Query("SELECT COUNT(o) > 0 FROM Order o JOIN o.orderItems oi " +
            "WHERE o.user = :user AND oi.product.id = :productId AND o.status = 'COMPLETED'")
    boolean hasPurchasedProduct(@Param("user") User user, @Param("productId") Long productId);

    List<Order> findByStatus(String status);
}