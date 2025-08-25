package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ExpenseCategoryTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ExpenseTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Expense;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ExpenseRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpenseDAOTest {

    @Mock
    private ExpenseRepo expenseRepo;

    @InjectMocks
    private ExpenseDAO expenseDAO;

    private ExpenseCategory category;
    private Expense expense;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        category = ExpenseCategoryTestFactory.createExpenseCategory();
        expense = ExpenseTestFactory.createExpense(category);
    }

    @Test
    void testSaveExpense() {
        when(expenseRepo.save(expense)).thenReturn(expense);

        Expense saved = expenseDAO.saveExpense(expense);

        assertNotNull(saved);
        assertEquals("Electricity Bill", saved.getExpenseTitle());
        assertEquals(2500, saved.getExpenseAmount());
        assertEquals(category.getCategoryId(), saved.getExpenseCategory().getCategoryId());

        verify(expenseRepo, times(1)).save(expense);
    }

    @Test
    void testGetExpensesByCategory() {
        when(expenseRepo.findByExpenseCategory_CategoryId(category.getCategoryId()))
                .thenReturn(List.of(expense));

        List<Expense> result = expenseDAO.getExpensesByCategory(category.getCategoryId());

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Electricity Bill", result.get(0).getExpenseTitle());

        verify(expenseRepo, times(1)).findByExpenseCategory_CategoryId
                (category.getCategoryId());
    }

    @Test
    void testGetExpensesByMonth() {
        int year = LocalDate.now().getYear();
        int month = LocalDate.now().getMonthValue();

        when(expenseRepo.findByYearAndMonth(year, month)).thenReturn(List.of(expense));

        List<Expense> result = expenseDAO.getExpensesByMonth(year, month);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(2500, result.get(0).getExpenseAmount());

        verify(expenseRepo, times(1)).findByYearAndMonth(year, month);
    }
}
