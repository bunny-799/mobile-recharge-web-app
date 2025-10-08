package com.example.mobilerechargeweb.service;

import com.example.mobilerechargeweb.model.OperatorPlan;
import com.example.mobilerechargeweb.repository.OperatorPlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OperatorPlanService {

    private final OperatorPlanRepository planRepo;

    public OperatorPlanService(OperatorPlanRepository planRepo) {
        this.planRepo = planRepo;
    }

    public List<OperatorPlan> getAllPlans() {
        return planRepo.findAll();
    }

    public List<OperatorPlan> getPlansByOperator(String operator) {
        return planRepo.findByOperatorIgnoreCase(operator);
    }

    public Optional<OperatorPlan> getPlanById(Long id) {
        return planRepo.findById(id);
    }

    public OperatorPlan savePlan(OperatorPlan plan) {
        return planRepo.save(plan);
    }

    public void deletePlan(Long id) {
        planRepo.deleteById(id);
    }
}
