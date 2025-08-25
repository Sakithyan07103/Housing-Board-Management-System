package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ExpenseCategoryDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ExpenseDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ExpenseCategoryTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ExpenseTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ExpenseMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Expense;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpenseServiceImplTest {

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    @Mock
    private ExpenseDAO expenseDAO;

    @Mock
    private ExpenseCategoryDAO expenseCategoryDAO;

    @Mock
    private ExpenseMapper expenseMapper;

    private ExpenseCategory category;
    private Expense expense;
    private ExpenseDTO expenseDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        category = ExpenseCategoryTestFactory.createExpenseCategory();
        expense = ExpenseTestFactory.createExpense(category);

        expenseDTO = new ExpenseDTO();
        expenseDTO.setExpenseId(expense.getExpenseId());
        expenseDTO.setCategoryId(category.getCategoryId());
        expenseDTO.setExpenseTitle(expense.getExpenseTitle());
        expenseDTO.setExpenseAmount(expense.getExpenseAmount());
        expenseDTO.setExpenseDate(expense.getExpenseDate());
        expenseDTO.setExpenseNotes(expense.getExpenseNotes());
    }

    @Test
    void testEnterExpense_Success() {
        when(expenseMapper.expenseDTOToExpense(expenseDTO)).thenReturn(expense);
        when(expenseCategoryDAO.findById(category.getCategoryId())).thenReturn(Optional.of(category));
        when(expenseDAO.saveExpense(expense)).thenReturn(expense);
        when(expenseMapper.expenseToExpenseDTO(expense)).thenReturn(expenseDTO);

        ExpenseDTO result = expenseService.enterExpense(expenseDTO);

        assertNotNull(result);
        assertEquals(expenseDTO.getExpenseTitle(), result.getExpenseTitle());
        verify(expenseDAO, times(1)).saveExpense(expense);
    }

    @Test
    void testEnterExpense_CategoryNotFound() {
        when(expenseMapper.expenseDTOToExpense(expenseDTO)).thenReturn(expense);
        when(expenseCategoryDAO.findById(category.getCategoryId())).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> expenseService.enterExpense(expenseDTO));
        assertEquals("Category not found with id: " + category.getCategoryId(), exception.getMessage());
    }

    @Test
    void testGetExpenseReportByCategory() {
        when(expenseDAO.getExpensesByCategory(category.getCategoryId())).thenReturn(List.of(expense));
        when(expenseMapper.expenseListToDTOList(List.of(expense))).thenReturn(List.of(expenseDTO));

        List<ExpenseDTO> result = expenseService.getExpenseReportByCategory(category.getCategoryId());

        assertEquals(1, result.size());
        assertEquals(expenseDTO.getExpenseTitle(), result.get(0).getExpenseTitle());
    }

    @Test
    void testGetExpenseReportByMonth() {
        int year = LocalDate.now().getYear();
        int month = LocalDate.now().getMonthValue();

        when(expenseDAO.getExpensesByMonth(year, month)).thenReturn(List.of(expense));
        when(expenseMapper.expenseListToDTOList(List.of(expense))).thenReturn(List.of(expenseDTO));

        List<ExpenseDTO> result = expenseService.getExpenseReportByMonth(year, month);

        assertEquals(1, result.size());
        assertEquals(expenseDTO.getExpenseTitle(), result.get(0).getExpenseTitle());
    }
}
