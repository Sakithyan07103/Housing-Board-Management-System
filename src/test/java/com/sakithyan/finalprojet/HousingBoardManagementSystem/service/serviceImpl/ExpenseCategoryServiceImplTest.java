package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ExpenseCategoryDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ExpenseCategoryTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseCategoryDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ExpenseCategoryMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpenseCategoryServiceImplTest {

    @InjectMocks
    private ExpenseCategoryServiceImpl expenseCategoryService;

    @Mock
    private ExpenseCategoryDAO expenseCategoryDAO;

    @Mock
    private ExpenseCategoryMapper expenseCategoryMapper;

    private ExpenseCategory category;
    private ExpenseCategoryDTO categoryDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        category = ExpenseCategoryTestFactory.createExpenseCategory();

        categoryDTO = new ExpenseCategoryDTO();
        categoryDTO.setCategoryId(category.getCategoryId());
        categoryDTO.setCategoryName(category.getCategoryName());
        categoryDTO.setCategoryDescription(category.getCategoryDescription());
    }

    @Test
    void testCreateCategory_Success() {
        when(expenseCategoryMapper.toEntity(categoryDTO)).thenReturn(category);
        when(expenseCategoryDAO.save(category)).thenReturn(category);
        when(expenseCategoryMapper.toDTO(category)).thenReturn(categoryDTO);

        ExpenseCategoryDTO result = expenseCategoryService.createCategory(categoryDTO);

        assertNotNull(result);
        assertEquals(categoryDTO.getCategoryName(), result.getCategoryName());
        assertEquals(categoryDTO.getCategoryDescription(), result.getCategoryDescription());
    }
}
