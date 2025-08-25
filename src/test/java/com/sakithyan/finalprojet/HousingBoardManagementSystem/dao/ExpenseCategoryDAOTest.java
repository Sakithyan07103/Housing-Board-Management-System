package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory.ExpenseCategoryTestFactory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ExpenseCategoryRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpenseCategoryDAOTest {

    @Mock
    private ExpenseCategoryRepo expenseCategoryRepo;

    @InjectMocks
    private ExpenseCategoryDAO expenseCategoryDAO;

    private ExpenseCategory category;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        category = ExpenseCategoryTestFactory.createExpenseCategory();
    }

    @Test
    void testSaveCategory() {
        when(expenseCategoryRepo.save(category)).thenReturn(category);

        ExpenseCategory saved = expenseCategoryDAO.save(category);

        assertNotNull(saved);
        assertEquals("Utilities", saved.getCategoryName());
        assertEquals("Monthly utility expenses like water and electricity",
                saved.getCategoryDescription());
        verify(expenseCategoryRepo, times(1)).save(category);
    }

    @Test
    void testFindById() {
        when(expenseCategoryRepo.findById(1)).thenReturn(Optional.of(category));

        Optional<ExpenseCategory> found = expenseCategoryDAO.findById(1);

        assertTrue(found.isPresent());
        assertEquals("Utilities", found.get().getCategoryName());
        assertEquals("Monthly utility expenses like water and electricity",
                found.get().getCategoryDescription());
        verify(expenseCategoryRepo, times(1)).findById(1);
    }
}
