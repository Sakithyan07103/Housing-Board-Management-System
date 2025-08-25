package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ExpenseCategoryDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseCategoryDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper.ExpenseCategoryMapper;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExpenseCategoryServiceImpl {

    @Autowired
    private ExpenseCategoryDAO expenseCategoryDAO;

    @Autowired
    private ExpenseCategoryMapper expenseCategoryMapper;

    public ExpenseCategoryDTO createCategory(ExpenseCategoryDTO dto) {
        ExpenseCategory category = expenseCategoryMapper.toEntity(dto);
        ExpenseCategory saved = expenseCategoryDAO.save(category);
        return expenseCategoryMapper.toDTO(saved);
    }
}
