package com.insurance.healthinc.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "ai_insurance_recommendation")
@Data
public class AIInsuranceRecommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String insuranceType; // HEALTH / BIKE / CAR

    private String provider; // OPENAI / INTERNAL

    @Column(columnDefinition = "json")
    private String aiResponseJson;

    private String aiVersion;

    private LocalDateTime createdAt;
}
