package com.example.mobilerechargeweb.repository;

import com.example.mobilerechargeweb.model.RechargeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RechargeTransactionRepository extends JpaRepository<RechargeTransaction, Long> {
    List<RechargeTransaction> findByUserId(Long userId);
    List<RechargeTransaction> findByPlanId(Long planId);
    List<RechargeTransaction> findByPlanOperatorIgnoreCase(String operator);
}
