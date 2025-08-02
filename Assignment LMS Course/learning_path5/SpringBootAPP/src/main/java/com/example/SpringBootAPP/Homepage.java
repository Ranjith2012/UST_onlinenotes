package com.example.SpringBootAPP;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homepage {
	
	@RequestMapping("/")
	public String home() {
		return "Welcome Home Page";
	}
}
