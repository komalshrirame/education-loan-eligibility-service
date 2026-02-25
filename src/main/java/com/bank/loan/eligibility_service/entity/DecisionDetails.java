package com.bank.loan.eligibility_service.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.time.LocalDate;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DecisionDetails {

    private String riskCategory; // better → enum
    private Boolean eligible;
    private String rejectionReason;
    private LocalDate decisionDate;
}
