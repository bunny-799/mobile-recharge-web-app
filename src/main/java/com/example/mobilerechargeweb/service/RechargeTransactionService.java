package com.example.mobilerechargeweb.service;

import com.example.mobilerechargeweb.model.OperatorPlan;
import com.example.mobilerechargeweb.model.RechargeTransaction;
import com.example.mobilerechargeweb.model.User;
import com.example.mobilerechargeweb.repository.OperatorPlanRepository;
import com.example.mobilerechargeweb.repository.RechargeTransactionRepository;
import com.example.mobilerechargeweb.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RechargeTransactionService {

    private final RechargeTransactionRepository txRepo;
    private final UserRepository userRepo;
    private final OperatorPlanRepository planRepo;

    public RechargeTransactionService(RechargeTransactionRepository txRepo,
                                      UserRepository userRepo,
                                      OperatorPlanRepository planRepo) {
        this.txRepo = txRepo;
        this.userRepo = userRepo;
        this.planRepo = planRepo;
    }

    @Transactional
    public RechargeTransaction recharge(Long userId, Long planId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        OperatorPlan plan = planRepo.findById(planId).orElseThrow(() -> new RuntimeException("Plan not found"));

        RechargeTransaction tx = new RechargeTransaction();
        tx.setMobileNumber(user.getMobileNumber());
        tx.setAmount(plan.getAmount());
        tx.setTimestamp(LocalDateTime.now());
        tx.setUser(user);
        tx.setPlan(plan);

        if (user.getWalletBalance() >= plan.getAmount()) {
            user.setWalletBalance(user.getWalletBalance() - plan.getAmount());
            userRepo.save(user);
            tx.setStatus("SUCCESS");
        } else {
            tx.setStatus("FAILED");
        }

        return txRepo.save(tx);
    }

    public List<RechargeTransaction> getTransactionsByUser(Long userId) {
        return txRepo.findByUserId(userId);
    }
}
