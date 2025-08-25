package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ExpenseServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class ExpenseControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private ExpenseController expenseController;


    @Mock
    private ExpenseServiceImpl expenseService;

    private static final String EXPENSE_REQUEST_BODY =
            "{\"expenseId\":1,\"categoryId\":1,\"expenseTitle\":\"Lunch\",\"expenseAmount\":250," +
                    "\"expenseDate\":\"2025-08-20\",\"expenseNotes\":\"Team lunch\"}";

    private static final String EXPENSE_RESPONSE_BODY = EXPENSE_REQUEST_BODY;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(expenseController).build();
    }

    @Test
    public void testEnterExpense() throws Exception {
        ExpenseDTO responseDto = new ExpenseDTO(1, 1, "Lunch", 250,
                LocalDate.of(2025, 8, 20), "Team lunch");

        when(expenseService.enterExpense(any())).thenReturn(responseDto);

        mockMvc.perform(MockMvcRequestBuilders.post("/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(EXPENSE_REQUEST_BODY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.expenseTitle").value("Lunch"))
                .andExpect(jsonPath("$.expenseAmount").value(250))
                .andExpect(jsonPath("$.expenseDate").value("2025-08-20"))
                .andExpect(jsonPath("$.expenseNotes").value("Team lunch"));
    }


    @Test
    public void testGetExpensesByCategory() throws Exception {
        List<ExpenseDTO> responseList = Arrays.asList(
                new ExpenseDTO(1, 1, "Lunch", 250,
                        LocalDate.of(2025, 8, 20), "Team lunch"),
                new ExpenseDTO(2, 1, "Dinner", 300,
                        LocalDate.of(2025, 8, 19), "Client dinner")
        );

        when(expenseService.getExpenseReportByCategory(anyInt())).thenReturn(responseList);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/expenses/1")
                .contentType(MediaType.APPLICATION_JSON));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertTrue(result.andReturn().getResponse().getContentAsString().contains("Lunch"));
    }

    @Test
    public void testGetExpensesByMonth() throws Exception {
        List<ExpenseDTO> responseList = Arrays.asList(
                new ExpenseDTO(1, 1, "Lunch", 250,
                        LocalDate.of(2025, 8, 20), "Team lunch")
        );

        when(expenseService.getExpenseReportByMonth(anyInt(), anyInt())).thenReturn(responseList);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.get("/expenses/2025/8")
                .contentType(MediaType.APPLICATION_JSON));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertTrue(result.andReturn().getResponse().getContentAsString().contains("Lunch"));
    }
}
