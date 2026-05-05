package com.expensetracker.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.expensetracker.entity.Income;
import com.expensetracker.entity.User;
import com.expensetracker.repository.IncomeRepository;
import com.expensetracker.repository.UserRepository;

@Service
public class IncomeService {
	private IncomeRepository incomeRepository;
	private UserRepository userRepository;

	public IncomeService(IncomeRepository incomeRepository, UserRepository userRepository) {
		this.incomeRepository = incomeRepository;
		this.userRepository = userRepository;
	}


	public Income addIncome(Income income) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByUsername(username).orElse(null);
		income.setUser(user);
		return incomeRepository.save(income);
	}
	
	public List<Income> getAllIncome(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return incomeRepository.findByUserUsername(username);
	}
	
	public Income getIncomeById(Long id) {
		return incomeRepository.findById(id).orElse(null);
	}
	
	public Income updateIncome(Long id,Income updatedIncome) {
		Income existingIncome = incomeRepository.findById(id).orElse(null);
		if(existingIncome==null) {
			return null;
		}
		
		existingIncome.setAmount(updatedIncome.getAmount());;
		existingIncome.setSource(updatedIncome.getSource());
		existingIncome.setDate(updatedIncome.getDate());
		
		return incomeRepository.save(existingIncome);
	}
	
	public String deleteIncome(Long id){
		if(!incomeRepository.existsById(id)) {
			return "Income not found";
		}
		
		incomeRepository.deleteById(id);
		return "Income deleted successfully";
	}
	
}
