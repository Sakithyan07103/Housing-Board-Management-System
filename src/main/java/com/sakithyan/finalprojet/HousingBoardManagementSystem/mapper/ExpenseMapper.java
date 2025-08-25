package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    @Mapping(source = "expenseCategory.categoryId", target = "categoryId")
    ExpenseDTO expenseToExpenseDTO(Expense expense);

    @Mapping(source = "categoryId", target = "expenseCategory.categoryId")
    Expense expenseDTOToExpense(ExpenseDTO dto);

    List<ExpenseDTO> expenseListToDTOList(List<Expense> expenses);
}