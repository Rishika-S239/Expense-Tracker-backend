package com.expensetracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.expensetracker.entity.Income;

public interface IncomeRepository extends JpaRepository<Income, Long> {
	List<Income> findByUserUsername(String username);
}
