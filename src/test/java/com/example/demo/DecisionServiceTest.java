package com.example.demo;

import com.example.demo.service.DecisionService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecisionServiceTest {

    DecisionService service = new DecisionService();

    @Test
    void approveCase() {
        assertEquals("APPROVED", service.evaluateDecision(750));
    }

    @Test
    void manualReviewCase() {
        assertEquals("MANUAL_REVIEW", service.evaluateDecision(600));
    }

    @Test
    void rejectCase() {
        assertEquals("REJECTED", service.evaluateDecision(400));
    }
}