# Resilient Decision System – Architecture

## Overview
This system implements a configurable workflow decision platform that processes requests, evaluates rules, records decisions, and maintains audit information.

## System Components

1. API Controller  
   Receives incoming workflow requests and returns decisions.

2. Rule Evaluation Engine  
   Evaluates business rules based on request data.

3. State Management  
   Maintains processed request records to ensure idempotency.

4. Audit Logging  
   Each decision contains rule explanation and timestamp.

## Data Flow

Client Request
→ API Controller
→ Rule Evaluation
→ Decision Response

## Failure Handling

External dependencies can fail. The system simulates such failures and demonstrates resilience through controlled processing.

## Idempotency

Requests include a `request_id`. Duplicate requests return previously computed results.

## Configurability

Business rules are defined in `rules.json`. Updating the configuration allows workflow changes without code modification.

## Scaling Considerations

Future improvements can include:

- Database-backed state management
- Distributed workflow processing
- Message queues for asynchronous processing