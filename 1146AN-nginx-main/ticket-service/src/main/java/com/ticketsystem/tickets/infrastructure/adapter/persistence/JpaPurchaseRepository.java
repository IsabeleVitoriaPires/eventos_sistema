package com.ticketsystem.tickets.infrastructure.adapter.persistence;

import com.ticketsystem.tickets.domain.model.Purchase;
import com.ticketsystem.tickets.domain.port.out.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaPurchaseRepository implements PurchaseRepository {

    private final SpringDataPurchaseJpa jpa;

    @Override
    public Purchase save(Purchase purchase) {
        return jpa.save(purchase);
    }

    @Override
    public Optional<Purchase> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Purchase> findByPurchaseCode(String purchaseCode) {
        return jpa.findByPurchaseCode(purchaseCode);
    }

    @Override
    public List<Purchase> findByUserId(Long userId) {
        return jpa.findByUserId(userId);
    }

    @Override
    public List<Purchase> findByEventId(Long eventId) {
        return jpa.findByEventId(eventId);
    }

    @Override
    public long countByEventId(Long eventId) {
        return jpa.countByEventId(eventId);
    }

    @Override
    public BigDecimal sumTotalAmountByEventId(Long eventId) {
        return jpa.sumTotalAmountByEventId(eventId);
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}
