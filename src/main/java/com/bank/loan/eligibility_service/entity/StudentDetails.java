package com.bank.loan.eligibility_service.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDetails {

    private Integer age;
    private String studentId;
    private String studentName;
    private String studentEmail;
    private String studentMobile;
    private String panNumber;
    private String aadhaarNumber;



}
