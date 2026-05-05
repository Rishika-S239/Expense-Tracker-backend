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

import com.expensetracker.entity.Income;
import com.expensetracker.service.IncomeService;

@RestController
@RequestMapping("/income")
public class IncomeController {
	
	private IncomeService incomeService;

	public IncomeController(IncomeService incomeService) {
		super();
		this.incomeService = incomeService;
	}
	
	@PostMapping
	public Income addIncome(@RequestBody Income income) {
		return incomeService.addIncome(income);
	}
	
	@GetMapping
	public List<Income> getAllIncome(){
		return incomeService.getAllIncome();
	}
	
	@GetMapping("/{id}")
	public Income getIncomeById(@PathVariable Long id) {
		return incomeService.getIncomeById(id);
	}
	
	@PutMapping("/{id}")
	public Income updateIncome(@PathVariable Long id, @RequestBody Income income) {
		return incomeService.updateIncome(id, income);
	}
	
	@DeleteMapping("/{id}")
	public String deleteIncome(@PathVariable Long id) {
		return incomeService.deleteIncome(id);
	}
}
