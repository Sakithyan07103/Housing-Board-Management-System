package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseCategoryDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ExpenseCategoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense-categories")
public class ExpenseCategoryController {

    @Autowired
    private ExpenseCategoryServiceImpl expenseCategoryService;

    @PostMapping("")
    public ResponseEntity<ExpenseCategoryDTO> createCategory(@RequestBody ExpenseCategoryDTO dto) {
        return ResponseEntity.ok(expenseCategoryService.createCategory(dto));
    }
}
