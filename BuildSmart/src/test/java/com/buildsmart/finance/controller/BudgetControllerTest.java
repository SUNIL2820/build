package com.buildsmart.finance.controller;

import com.buildsmart.common.enums.BudgetCategory;
import com.buildsmart.common.enums.BudgetStatus;
import com.buildsmart.finance.dto.BudgetRequest;
import com.buildsmart.finance.dto.BudgetResponse;
import com.buildsmart.finance.service.BudgetService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class BudgetControllerTest {

        @Mock
        private BudgetService budgetService;

        @InjectMocks
        private BudgetController budgetController;

        private MockMvc mockMvc;
        private ObjectMapper objectMapper;

        @BeforeEach
        void setUp() {
                mockMvc = MockMvcBuilders.standaloneSetup(budgetController).build();
                objectMapper = new ObjectMapper();
        }

        @Test
        void shouldCreateBudgetSuccessfully() throws Exception {
                String projectId = "1";
                BudgetRequest request = new BudgetRequest(
                                projectId,
                                BudgetCategory.LABOR,
                                BigDecimal.valueOf(100000),
                                BigDecimal.valueOf(0));

                BudgetResponse response = new BudgetResponse(
                                "BUD001",
                                projectId,
                                BudgetCategory.LABOR,
                                BigDecimal.valueOf(100000),
                                BigDecimal.valueOf(0),
                                BigDecimal.valueOf(100000),
                                BudgetStatus.UNDER_BUDGET);

                when(budgetService.createBudget(any(BudgetRequest.class))).thenReturn(response);

                mockMvc.perform(post("/api/finance/budgets")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.budgetId").value("BUD001"))
                                .andExpect(jsonPath("$.projectId").value(projectId));
        }

        @Test
        void shouldReturnBadRequestWhenValidationFails() throws Exception {

                mockMvc.perform(post("/api/finance/budgets")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "projectId": "",
                                                  "category": "LABOR",
                                                  "plannedAmount": 120000,
                                                  "actualAmount": 0
                                                }
                                                """))
                                .andExpect(status().isBadRequest());
        }

        @Test
        void shouldReturnBadRequestWhenCategoryIsNull() throws Exception {

                mockMvc.perform(post("/api/finance/budgets")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "projectId": "1",
                                                  "plannedAmount": 120000,
                                                  "actualAmount": 0
                                                }
                                                """))
                                .andExpect(status().isBadRequest());
        }

        @Test
        void shouldReturnBadRequestWhenPlannedAmountIsNegative() throws Exception {

                mockMvc.perform(post("/api/finance/budgets")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "projectId": "1",
                                                  "category": "LABOR",
                                                  "plannedAmount": -1000,
                                                  "actualAmount": 0
                                                }
                                                """))
                                .andExpect(status().isBadRequest());
        }
}
