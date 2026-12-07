package com.example.expense_tracker.repository;

import com.example.expense_tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserEmailOrderByDateDesc(String email);

    @Modifying
    @Query("delete from Expense e where e.id = :id and e.user.id in (select u.id from User u where u.email = :email)")
    int deleteOwnedExpense(Long id, String email);
}
