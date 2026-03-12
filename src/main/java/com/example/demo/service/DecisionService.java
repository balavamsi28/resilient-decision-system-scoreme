package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class DecisionService {

    public String evaluateDecision(int creditScore) {
        if (creditScore > 700) {
            return "APPROVED";
        } else if (creditScore >= 500) {
            return "MANUAL_REVIEW";
        } else {
            return "REJECTED";
        }
    }
}