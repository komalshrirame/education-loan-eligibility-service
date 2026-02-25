package com.bank.loan.eligibility_service.controller;

import com.bank.loan.eligibility_service.service.EligibilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/eligibility")
@RequiredArgsConstructor
public class EligibilityController {


    private final EligibilityService eligibilityService;



}
