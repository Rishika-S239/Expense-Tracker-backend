package com.expensetracker.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="income")
public class Income {
	
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private double amount;
   private String source;
   private LocalDate date;
   
   @ManyToOne
   @JoinColumn(name="user_id")
   private User user;
   
   public Income() {
	super();
	// TODO Auto-generated constructor stub
   }
   public Income(Long id, double amount, String source, LocalDate date) {
	super();
	this.id = id;
	this.amount = amount;
	this.source = source;
	this.date = date;
   }
   public Long getId() {
	return id;
   }
   public void setId(Long id) {
	this.id = id;
   }
   public double getAmount() {
	return amount;
   }
   public void setAmount(double amount) {
	this.amount = amount;
   }
   public String getSource() {
	return source;
   }
   public void setSource(String source) {
	this.source = source;
   }
   public LocalDate getDate() {
	return date;
   }
   public void setDate(LocalDate date) {
	this.date = date;
   }
   public User getUser() {
	return user;
   }
   public void setUser(User user) {
	this.user = user;
   }
   
   
   

}
