package com.sakithyan.finalprojet.HousingBoardManagementSystem.data_factory;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;

public class ExpenseCategoryTestFactory {

    public static ExpenseCategory createExpenseCategory() {
        return
                ExpenseCategory.builder()
                        .categoryId(1)
                        .categoryName("Utilities")
                        .categoryDescription("Monthly utility expenses like water and electricity")
                        .build();

    }
}
