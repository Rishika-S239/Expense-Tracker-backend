package com.expensetracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.expensetracker.entity.Category;
import com.expensetracker.repository.CategoryRepository;

@Service
public class CategoryService {

	private CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		super();
		this.categoryRepository = categoryRepository;
	}
	
	public Category addCategory(Category category) {
		return categoryRepository.save(category);
	}
	
	public List<Category> getAllCategories(){
		return categoryRepository.findAll();
	}
	
	public String deleteCategory(Long id) {
		if(!categoryRepository.existsById(id)) {
			return "Category not found";
		}
		
		categoryRepository.deleteById(id);
		return "Category deleted successfully";
	}
}
