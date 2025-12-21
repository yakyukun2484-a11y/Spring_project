package com.example.demo.minus.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.minus.service.MinusService;

@Controller
public class MinusController {
	private final MinusService minusService;

	public MinusController(MinusService minusService) {
		this.minusService = minusService;
	}

	@GetMapping("minus")
	public String minus(@RequestParam(name = "minuend", required = false) Integer minuend,
			@RequestParam(name = "subtrahend", required = false) Integer subtrahend, Model model) {
		String result = "";
		if (minuend != null && subtrahend != null) {
			result = String.valueOf(minusService.minus(minuend, subtrahend));
			model.addAttribute("result", result);
		}
		//		result = String.valueOf(minusService.minus(minuend, subtrahend));
		//		model.addAttribute("result", result);
		return "minus.html";
	}

}
