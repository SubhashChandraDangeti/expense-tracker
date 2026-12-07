package com.example.expense_tracker.service;

import com.example.expense_tracker.model.Category;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.model.User;
import com.example.expense_tracker.model.dto.ExpenseRequest;
import com.example.expense_tracker.repository.CategoryRepository;
import com.example.expense_tracker.repository.ExpenseRepository;
import com.example.expense_tracker.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          CategoryRepository categoryRepository,
                          UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public List<Expense> getExpenses(String email) {
        return expenseRepository.findByUserEmailOrderByDateDesc(email);
    }

    public List<Category> getCategories() {
        return categoryRepository.findAllByOrderById();
    }

    public Expense addExpense(String email, ExpenseRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        var requestedCategory = request.categoryId() == null
                ? categoryRepository.findByName("Other")
                : categoryRepository.findById(request.categoryId());
        Category category = requestedCategory
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown category"));
        LocalDate date = request.date() == null ? LocalDate.now() : request.date();
        if (date.getYear() < 1000 || date.getYear() > 9999) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date must be between years 1000 and 9999");
        }

        Expense expense = new Expense();
        expense.setTitle(request.title().trim());
        expense.setAmount(request.amount());
        expense.setCategory(category);
        expense.setUser(user);
        expense.setDate(date);
        expense.setNote(request.note());
        return expenseRepository.save(expense);
    }

    @Transactional
    public void deleteExpense(String email, Long id) {
        // Check ownership in the delete query so another account's expense cannot be removed.
        if (expenseRepository.deleteOwnedExpense(id, email) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Expense not found");
        }
    }
}
