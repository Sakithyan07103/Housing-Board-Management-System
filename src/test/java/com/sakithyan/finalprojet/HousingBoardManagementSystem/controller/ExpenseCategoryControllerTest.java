package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseCategoryDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ExpenseCategoryServiceImpl;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class ExpenseCategoryControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private ExpenseCategoryController expenseCategoryController;

    @Mock
    private ExpenseCategoryServiceImpl expenseCategoryService;

    private static final String CATEGORY_REQUEST_BODY =
            "{\"categoryId\":1,\"categoryName\":\"Food\",\"categoryDescription\":\"Daily food expenses\"}";

    private static final String CATEGORY_RESPONSE_BODY = CATEGORY_REQUEST_BODY;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(expenseCategoryController).build();
    }

    @Test
    public void testCreateCategory() throws Exception {
        ExpenseCategoryDTO responseDto = new ExpenseCategoryDTO(1, "Food",
                "Daily food expenses");

        when(expenseCategoryService.createCategory(any())).thenReturn(responseDto);

        ResultActions result = mockMvc.perform(MockMvcRequestBuilders.post("/expense-categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(CATEGORY_REQUEST_BODY));

        Assertions.assertEquals(HttpStatus.OK.value(), result.andReturn().getResponse().getStatus());
        Assertions.assertEquals(CATEGORY_RESPONSE_BODY,
                result.andReturn().getResponse().getContentAsString());
    }
}
