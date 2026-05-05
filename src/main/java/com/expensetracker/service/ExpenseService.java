package com.expensetracker.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.UserRepository;

@Service
public class ExpenseService {
	private ExpenseRepository expenseRepository;
	private UserRepository userRepository;

	public ExpenseService(ExpenseRepository expenserepository, UserRepository userRepository) {
		this.expenseRepository = expenserepository;
		this.userRepository = userRepository;
	}

 
	//add
	public Expense addExpense(Expense expense) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByUsername(username).orElse(null);
		expense.setUser(user);
		return expenseRepository.save(expense);
	}
	
	//get all
	public List<Expense> getAllExpenses(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return expenseRepository.findByUserUsername(username);
	}
	
	//get by id
	public Expense getExpenseById(Long id) {
		return expenseRepository.findById(id).orElse(null);
	}
	
	//update
	public Expense updateExpense(Long id, Expense updatedExpense) {
		Expense existingExpense = expenseRepository.findById(id).orElse(null);
		if(existingExpense == null) {
			return null;
		}
		existingExpense.setAmount(updatedExpense.getAmount());
		existingExpense.setDescription(updatedExpense.getDescription());
		existingExpense.setCategory(updatedExpense.getCategory());
		existingExpense.setDate(updatedExpense.getDate());
		
		return expenseRepository.save(existingExpense);
	}
	
	//delete
	public String deleteExpense(Long id) {
		if(!expenseRepository.existsById(id)) {
			return "Expense not found";
		}
		expenseRepository.deleteById(id);
		return "Expense Deleted successfully";
	}
	
}
