package com.sakithyan.finalprojet.HousingBoardManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_id")
    private int expenseId;

    @ManyToOne
    @JoinColumn(name = "categoryId")
    private ExpenseCategory expenseCategory;

    @Column(name = "title")
    private String expenseTitle;

    @Column(name = "amount")
    private int expenseAmount;

    @Column(name = "date")
    private LocalDate expenseDate;

    @Column(name = "notes")
    private String expenseNotes;
}
