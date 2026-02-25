package com.bank.loan.eligibility_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EligibilityResponseDTO {
private Boolean eligible;
private String riskCategory;
private String message;

}
