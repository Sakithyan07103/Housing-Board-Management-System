package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseCategoryDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.ExpenseCategory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExpenseCategoryMapper {
    ExpenseCategoryDTO toDTO(ExpenseCategory expenseCategory);

    ExpenseCategory toEntity(ExpenseCategoryDTO dto);
}
