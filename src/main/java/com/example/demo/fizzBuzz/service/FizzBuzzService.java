package com.example.demo.fizzBuzz.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class FizzBuzzService {

	public String checkFizzBuzz(int num) {
		String result = "";
		if (num % 15 == 0) {
			result = "FizzBuzz";
		} else if (num % 3 == 0) {
			result = "Fizz";
		} else if (num % 5 == 0) {
			result = "Buzz";
		} else {
			result = String.valueOf(num);
		}
		return result;
	}

	public List<String> fizzBuzz() {
		List<String> results = new ArrayList<>();
		for (int i = 0; i <= 100; i++) {
			results.add(checkFizzBuzz(i));
		}
		return results;
	}
}
