package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component
public class EmployeeBonusCalculator {
	double employeeSalary;
	double bonusPercentage;
	public EmployeeBonusCalculator() {
		super();
		employeeSalary = 5000;
		bonusPercentage = 15;
	}
	
	public double calculateBonus() {
		return employeeSalary * bonusPercentage / 10;
	}
	
}
