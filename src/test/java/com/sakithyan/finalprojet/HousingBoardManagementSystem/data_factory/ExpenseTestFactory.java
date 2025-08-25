package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Expense;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;

import java.time.LocalDate;

public class ExpenseTestFactory {

    public static Expense createExpense(ExpenseCategory category) {
        return Expense.builder()
                .expenseId(1)
                .expenseCategory(category)
                .expenseTitle("Electricity Bill")
                .expenseAmount(2500)
                .expenseDate(LocalDate.now())
                .expenseNotes("Paid via online banking")
                .build();
    }
}
