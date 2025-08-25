package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ExpenseCategoryDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ExpenseDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ExpenseMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Expense;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl {

    @Autowired
    private ExpenseDAO expenseDAO;

    @Autowired
    private ExpenseCategoryDAO expenseCategoryDAO;

    @Autowired
    private ExpenseMapper expenseMapper;

    public ExpenseDTO enterExpense(ExpenseDTO dto) {
        Expense expense = expenseMapper.expenseDTOToExpense(dto);

        ExpenseCategory category = expenseCategoryDAO.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + dto.getCategoryId()));

        expense.setExpenseCategory(category);

        Expense saved = expenseDAO.saveExpense(expense);
        return expenseMapper.expenseToExpenseDTO(saved);
    }

    public List<ExpenseDTO> getExpenseReportByCategory(int categoryId) {
        List<Expense> expenses = expenseDAO.getExpensesByCategory(categoryId);
        return expenseMapper.expenseListToDTOList(expenses);
    }

    public List<ExpenseDTO> getExpenseReportByMonth(int year, int month) {
        List<Expense> expenses = expenseDAO.getExpensesByMonth(year, month);
        return expenseMapper.expenseListToDTOList(expenses);
    }
}
