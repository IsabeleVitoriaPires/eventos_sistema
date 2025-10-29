package com.ticketsystem.tickets.infrastructure.adapter.persistence;

import com.ticketsystem.tickets.domain.model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface SpringDataPurchaseJpa extends JpaRepository<Purchase, Long> {
    
    Optional<Purchase> findByPurchaseCode(String purchaseCode);
    
    List<Purchase> findByUserId(Long userId);
    
    List<Purchase> findByEventId(Long eventId);
    
    long countByEventId(Long eventId);
    
    @Query("SELECT COALESCE(SUM(p.totalAmount), 0) FROM Purchase p WHERE p.eventId = :eventId")
    BigDecimal sumTotalAmountByEventId(Long eventId);
}
