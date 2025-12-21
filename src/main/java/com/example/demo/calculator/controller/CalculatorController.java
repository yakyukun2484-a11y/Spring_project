package com.example.demo.calculator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.calculator.service.CalculatorService;

@Controller
public class CalculatorController {
	private final CalculatorService calculatorService;

	public CalculatorController(CalculatorService calculatorService) {
		this.calculatorService = calculatorService;
	}

	@GetMapping("calculator")
	public String calculator(@RequestParam(name = "num1", required = false) Integer num1,
			@RequestParam(name = "selecter", required = false) String selecter,
			@RequestParam(name = "num2", required = false) Integer num2, Model model) {
		String result = "";
		if ("division".equals(selecter) && num2 == 0) {
			model.addAttribute("num1", num1);
			model.addAttribute("selecter", selecter);
			model.addAttribute("num2", num2);
			model.addAttribute("result", "ゼロ除算はできません");
		}else if (num1 != null && num2 != null) {
			result = String.valueOf(calculatorService.calculator(num1, selecter, num2));
			model.addAttribute("num1", num1);
			model.addAttribute("selecter", selecter);
			model.addAttribute("num2", num2);
			model.addAttribute("result", result);
		}
		return "calculator.html";
	}

}
