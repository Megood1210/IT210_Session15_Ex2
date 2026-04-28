package com.session15.bai2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findById(Long id);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Order o 
        SET o.status = 'CANCELLED' 
        WHERE o.id = :orderId 
        AND o.status <> 'DELIVERED'
    """)
    int cancelFraudulentOrder(@Param("orderId") Long orderId);

    boolean existsById(Long id);

    @Query("SELECT o.status FROM Order o WHERE o.id = :orderId")
    String findStatusById(@Param("orderId") Long orderId);
}