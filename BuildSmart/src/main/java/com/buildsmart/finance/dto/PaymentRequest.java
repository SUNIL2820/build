package com.buildsmart.finance.dto;

import com.buildsmart.common.enums.PaymentStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymentRequest(
                @NotBlank String invoiceId,
                @NotNull LocalDate date,
                @NotNull PaymentStatus status) {
}
