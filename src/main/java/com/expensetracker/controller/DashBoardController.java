package com.expensetracker.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.IncomeRepository;

@RestController
@RequestMapping("/dashboard")
public class DashBoardController {

	private ExpenseRepository expenseRepository;
	private IncomeRepository incomeRepository;
	public DashBoardController(ExpenseRepository expenseRepository, IncomeRepository incomeRepository) {
		super();
		this.expenseRepository = expenseRepository;
		this.incomeRepository = incomeRepository;
	}
	
	@GetMapping("/summary")
	public Map<String,Double> getSummary(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		double totalExpense = expenseRepository.findByUserUsername(username)
				.stream().mapToDouble(e -> e.getAmount()).sum();
		
		double totalIncome = incomeRepository.findByUserUsername(username).stream().mapToDouble(i -> i.getAmount()).sum();
		
		double balance = totalIncome-totalExpense;
		
		Map<String, Double> response = new HashMap<>();
		response.put("totalIncome", totalIncome);
		response.put("totalExpense", totalExpense);
		response.put("balance", balance);
		
		return response;
   }
	
	@GetMapping("/category-report")
	public Map<String, Double> getCategoryReport(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		List<Object[]> data = expenseRepository.getCategoryWiseExpense(username);
		
		Map<String, Double> report = new HashMap<>();
		
		for(Object[] row: data) {
			String categoryName = (String) row[0];
			Double totalAmount = (Double) row[1];
			
			report.put(categoryName, totalAmount);
		}
		
		return report;
 }
}
