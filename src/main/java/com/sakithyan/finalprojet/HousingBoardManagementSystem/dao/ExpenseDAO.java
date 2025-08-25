package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;


import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Expense;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ExpenseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ExpenseDAO {

    @Autowired
    private ExpenseRepo expenseRepo;

    public Expense saveExpense(Expense expense) {
        return expenseRepo.save(expense);
    }

    public List<Expense> getExpensesByCategory(int categoryId) {
        return expenseRepo.findByExpenseCategory_CategoryId(categoryId);
    }

    public List<Expense> getExpensesByMonth(int year, int month) {
        return expenseRepo.findByYearAndMonth(year, month);
    }
}
