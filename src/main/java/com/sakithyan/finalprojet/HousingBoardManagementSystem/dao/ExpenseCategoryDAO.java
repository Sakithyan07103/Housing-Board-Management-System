package com.sakithyan.finalprojet.HousingBoardManagementSystem.dao;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.repository.ExpenseCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ExpenseCategoryDAO {

    @Autowired
    private ExpenseCategoryRepo expenseCategoryRepo;

    public ExpenseCategory save(ExpenseCategory category) {
        return expenseCategoryRepo.save(category);
    }

    public Optional<ExpenseCategory> findById(int id) {
        return expenseCategoryRepo.findById(id);
    }
}
