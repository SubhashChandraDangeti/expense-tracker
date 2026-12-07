package com.example.expense_tracker.controller;

import com.example.expense_tracker.model.Category;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.model.dto.ExpenseRequest;
import com.example.expense_tracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<Expense> getExpenses(Authentication authentication) {
        return expenseService.getExpenses(authentication.getName());
    }

    @GetMapping("/categories")
    public List<Category> getCategories() {
        return expenseService.getCategories();
    }

    @PostMapping
    public Expense addExpense(@Valid @RequestBody ExpenseRequest request, Authentication authentication) {
        return expenseService.addExpense(authentication.getName(), request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(@PathVariable Long id, Authentication authentication) {
        expenseService.deleteExpense(authentication.getName(), id);
    }
}
