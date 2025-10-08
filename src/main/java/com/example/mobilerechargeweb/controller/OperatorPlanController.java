package com.example.mobilerechargeweb.controller;

import com.example.mobilerechargeweb.model.OperatorPlan;
import com.example.mobilerechargeweb.service.OperatorPlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/plans")
public class OperatorPlanController {

    private final OperatorPlanService planService;

    public OperatorPlanController(OperatorPlanService planService) { this.planService = planService; }

    @GetMapping("/all")
    public List<OperatorPlan> getAllPlans() { return planService.getAllPlans(); }

    @GetMapping("/{operator}")
    public List<OperatorPlan> getPlansByOperator(@PathVariable String operator) {
        return planService.getPlansByOperator(operator);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<OperatorPlan> getPlanById(@PathVariable Long id) {
        Optional<OperatorPlan> plan = planService.getPlanById(id);
        return plan.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<OperatorPlan> addPlan(@RequestBody OperatorPlan plan) {
        return ResponseEntity.ok(planService.savePlan(plan));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<OperatorPlan> updatePlan(@PathVariable Long id, @RequestBody OperatorPlan updatedPlan) {
        Optional<OperatorPlan> planOpt = planService.getPlanById(id);
        if (planOpt.isEmpty()) return ResponseEntity.notFound().build();

        OperatorPlan plan = planOpt.get();
        plan.setOperator(updatedPlan.getOperator());
        plan.setPlanName(updatedPlan.getPlanName());
        plan.setAmount(updatedPlan.getAmount());

        return ResponseEntity.ok(planService.savePlan(plan));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePlan(@PathVariable Long id) {
        planService.deletePlan(id);
        return ResponseEntity.ok("Plan deleted successfully");
    }
}
