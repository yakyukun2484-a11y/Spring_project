package com.example.demo.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
	public int calculator(int num1, String selecter, int num2) {
		int result = 0;
		if ("plus".equals(selecter)) {
			result = num1 + num2;
		} else if ("minus".equals(selecter)) {
			result = num1 - num2;
		} else if ("multiplication".equals(selecter)) {
			result = num1 * num2;
		} else if ("division".equals(selecter)) {
			result = num1 / num2;
		}

		return result;
	}

}
