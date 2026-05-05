package com.expensetracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.expensetracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {

	@Query
	("SELECT e.category.name, SUM(e.amount) FROM Expense e Where e.user.username= :username Group By e.category.name")
	List<Object[]> getCategoryWiseExpense(@Param("username") String username);
	List<Expense> findByUserUsername(String username);
}
