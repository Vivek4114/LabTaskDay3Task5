package com.nit.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.sbean.EmployeeBonusCalculator;

public class DisplayEmployeeBonus {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/config/Appconfig.xml");
		EmployeeBonusCalculator ebc = ctx.getBean(EmployeeBonusCalculator.class);
		double calculateBonus = ebc.calculateBonus();
		System.out.println("Total Bonus is : " + calculateBonus);
	}

}
