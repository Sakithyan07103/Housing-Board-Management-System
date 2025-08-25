package com.sakithyan.finalprojet.HousingBoardManagementSystem.controller;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ExpenseDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.ExpenseServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseServiceImpl expenseService;

    @PostMapping
    public ExpenseDTO enterExpense(@RequestBody ExpenseDTO expenseDTO) {
        return expenseService.enterExpense(expenseDTO);
    }

    @GetMapping("/{categoryId}")
    public List<ExpenseDTO> getExpensesByCategory(@PathVariable int categoryId) {
        return expenseService.getExpenseReportByCategory(categoryId);
    }

    @GetMapping("/{year}/{month}")
    public List<ExpenseDTO> getExpensesByMonth(@PathVariable int year, @PathVariable int month) {
        return expenseService.getExpenseReportByMonth(year, month);
    }
}