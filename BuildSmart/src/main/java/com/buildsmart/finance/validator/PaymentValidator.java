package com.buildsmart.finance.validator;

import com.buildsmart.finance.dto.PaymentRequest;
import org.springframework.stereotype.Component;

@Component
public class PaymentValidator {
    public void validate(PaymentRequest request) {
        if (request.invoiceId() == null || request.invoiceId().isBlank()) {
            throw new IllegalArgumentException("Invoice ID cannot be blank");
        }
        if (request.date() == null) {
            throw new IllegalArgumentException("Payment date cannot be null");
        }
        if (request.status() == null) {
            throw new IllegalArgumentException("Payment status cannot be null");
        }
    }
}
