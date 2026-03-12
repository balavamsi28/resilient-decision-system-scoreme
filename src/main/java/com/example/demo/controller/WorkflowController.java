package com.example.demo.controller;

import com.example.demo.service.DecisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/workflow")
public class WorkflowController {

    @Autowired
    private DecisionService decisionService;

    // In-memory store for processed requests (idempotency)
    private Map<String, Map<String, Object>> processedRequests = new HashMap<>();

    @PostMapping("/process")
    public Map<String, Object> process(@RequestBody Map<String, Object> input) {

        Map<String, Object> response = new HashMap<>();

        // Validate request_id
        String requestId = input.getOrDefault("request_id", "").toString();
        if (requestId.isEmpty()) {
            response.put("status", "ERROR");
            response.put("message", "request_id is required");
            return response;
        }

        // Idempotency check
        if (processedRequests.containsKey(requestId)) {
            return processedRequests.get(requestId);
        }

        // Validate credit_score
        if (!input.containsKey("credit_score")) {
            response.put("status", "ERROR");
            response.put("message", "credit_score is required");
            return response;
        }

        int creditScore;

        try {
            creditScore = Integer.parseInt(input.get("credit_score").toString());
        } catch (Exception e) {
            response.put("status", "ERROR");
            response.put("message", "credit_score must be a valid number");
            return response;
        }

        // Evaluate decision using service layer
        String decision = decisionService.evaluateDecision(creditScore);

        // Determine rule explanation
        String ruleTriggered;
        if (creditScore > 700) {
            ruleTriggered = "credit_score > 700";
        } else if (creditScore >= 500) {
            ruleTriggered = "500 <= credit_score <= 700";
        } else {
            ruleTriggered = "credit_score < 500";
        }

        // Build response
        response.put("status", "SUCCESS");
        response.put("request_id", requestId);
        response.put("credit_score", creditScore);
        response.put("decision", decision);
        response.put("rule_triggered", ruleTriggered);
        response.put("timestamp", System.currentTimeMillis());

        // Save result for idempotency
        processedRequests.put(requestId, response);

        return response;
    }
}