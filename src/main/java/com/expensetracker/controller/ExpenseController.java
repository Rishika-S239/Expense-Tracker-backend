package com.expensetracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.entity.Expense;
import com.expensetracker.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

	private ExpenseService expenseService;

	public ExpenseController(ExpenseService expenseService) {
		this.expenseService = expenseService;
	}
	
	@PostMapping
	public Expense addExpense(@Valid @RequestBody Expense expense) {
		return expenseService.addExpense(expense);
	}
	
	@GetMapping
	public List<Expense> getAllExpense(){
		return expenseService.getAllExpenses();
	}
	
	@GetMapping("/{id}")
	public Expense getExpenseById(@PathVariable Long id) {
		return expenseService.getExpenseById(id);
	}
	
	@PutMapping("/{id}")
	public Expense updateExpense(@Valid @PathVariable Long id, @RequestBody Expense expense) {
		return expenseService.updateExpense(id, expense);
	}
	
	@DeleteMapping("/{id}")
		public String deleteExpense(@PathVariable Long id) {
			return expenseService.deleteExpense(id);
		}
	}
	

