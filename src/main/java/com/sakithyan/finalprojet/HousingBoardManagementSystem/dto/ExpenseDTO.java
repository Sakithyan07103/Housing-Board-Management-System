package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseDTO {
    private int expenseId;
    private int categoryId;
    private String expenseTitle;
    private int expenseAmount;
    private LocalDate expenseDate;
    private String expenseNotes;
}
