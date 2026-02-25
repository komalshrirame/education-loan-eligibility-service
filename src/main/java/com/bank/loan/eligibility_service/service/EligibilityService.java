package com.bank.loan.eligibility_service.service;

import com.bank.loan.eligibility_service.dto.EligibilityRequestDTO;
import com.bank.loan.eligibility_service.dto.EligibilityResponseDTO;
import org.springframework.stereotype.Service;

@Service
public interface EligibilityService {
    EligibilityResponseDTO checkEligibility(EligibilityRequestDTO request);

}
