package com.bank.loan.eligibility_service.entity;

import com.bank.loan.eligibility_service.enums.CollegeCategory;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "loan_eligibility")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanEligibility {

    @Id
    @GeneratedValue
    private UUID id;

    @Embedded
    private StudentDetails studentDetails;

    @Embedded
    private EducationDetails educationDetails;

    @Embedded
    private FinancialDetails financialDetails;

    @Embedded
    private CoApplicantDetails coApplicantDetails;

    @Embedded
    private DecisionDetails decisionDetails;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
}