package com.example.mobilerechargeweb.controller;

import com.example.mobilerechargeweb.model.RechargeTransaction;
import com.example.mobilerechargeweb.service.RechargeTransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recharge")
public class RechargeTransactionController {

    private final RechargeTransactionService rechargeService;

    public RechargeTransactionController(RechargeTransactionService rechargeService) {
        this.rechargeService = rechargeService;
    }

    @PostMapping("/")
    public ResponseEntity<RechargeTransaction> recharge(
            @RequestParam Long userId,
            @RequestParam Long planId) {
        try {
            RechargeTransaction tx = rechargeService.recharge(userId, planId);
            return ResponseEntity.ok(tx);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping("/user/{userId}")
    public List<RechargeTransaction> getTransactionsByUser(@PathVariable Long userId) {
        return rechargeService.getTransactionsByUser(userId);
    }
}
