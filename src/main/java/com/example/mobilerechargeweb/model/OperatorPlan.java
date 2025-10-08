package com.example.mobilerechargeweb.model;

import jakarta.persistence.*;

@Entity
@Table(name = "operator_plans")
public class OperatorPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String operator;
    private String planName;
    private double amount;

    public OperatorPlan() {}

    public OperatorPlan(String operator, String planName, double amount) {
        this.operator = operator;
        this.planName = planName;
        this.amount = amount;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
