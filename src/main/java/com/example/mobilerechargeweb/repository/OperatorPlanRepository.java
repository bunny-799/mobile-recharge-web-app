package com.example.mobilerechargeweb.repository;

import com.example.mobilerechargeweb.model.OperatorPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperatorPlanRepository extends JpaRepository<OperatorPlan, Long> {
    List<OperatorPlan> findByOperatorIgnoreCase(String operator);
}
