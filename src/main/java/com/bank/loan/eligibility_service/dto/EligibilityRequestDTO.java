package com.bank.loan.eligibility_service.dto;

import com.bank.loan.eligibility_service.enums.CollegeCategory;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EligibilityRequestDTO {

 @NotBlank(message = "student name is required")
private String studentName;

 @NotNull
 @Max(value = 900)
 @Min(value = 300)
private Integer creditScore;

 @NotNull
 @Positive
private Double annualIncome;

 @NotNull
 @Positive
private Double requestedAmount;

 @NotNull
 @Positive
private Double courseFees;

 @NotNull
private Boolean coApplicantPresent;

 @NotNull
private Boolean courseApproved;

 private CollegeCategory collegeCategory;

}
