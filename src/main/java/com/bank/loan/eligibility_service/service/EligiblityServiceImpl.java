package com.bank.loan.eligibility_service.service;

import com.bank.loan.eligibility_service.dto.EligibilityRequestDTO;
import com.bank.loan.eligibility_service.dto.EligibilityResponseDTO;
import com.bank.loan.eligibility_service.exception.BusinessException;

public class EligiblityServiceImpl implements EligibilityService{
    @Override
    public EligibilityResponseDTO checkEligibility(EligibilityRequestDTO request) {


        if(request.getAnnualIncome() == 0 || request.getCourseFees() == 0){
            throw new BusinessException("Income and Course Fees must be greater than zero");
        }

           boolean creditOk = request.getCreditScore() >= 650;
           boolean coApplicantOk = Boolean.TRUE.equals(request.getCoApplicantPresent());
           boolean courseOk=Boolean.TRUE.equals(request.getCourseApproved());


        double foir=( request.getRequestedAmount() /request.getAnnualIncome())*100;
        boolean foirOk = foir <= 60;


        double ltv=(request.getRequestedAmount()/request.getCourseFees())*100;
        boolean ltvOk = ltv <= 90;

        boolean eligible = creditOk && coApplicantOk && courseOk && foirOk && ltvOk;




        return null;
    }
}
