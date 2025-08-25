package com.sakithyan.finalprojet.HousingBoardManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseCategoryDTO {
    private int categoryId;
    private String categoryName;
    private String categoryDescription;
}
