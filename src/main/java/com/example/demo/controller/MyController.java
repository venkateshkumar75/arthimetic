package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.CalculatorService;

@Controller
public class MyController {
	
	@Autowired
	private CalculatorService calculatorService;
	
	 @GetMapping("/home")
	    public String showForm() {
	        return "index"; // shows index.html
	    }

	    @PostMapping("/calculate")
	    public String addNumbers(@RequestParam int num1, 
	                             @RequestParam int num2, @RequestParam("operation") String operation,
	                             Model model) {
	        int result = 0;
	        switch(operation) {
	        case "add": result = calculatorService.add(num1, num2);
	        break;
	        
	        case "sub": result = calculatorService.sub(num1, num2);
	        break;
	        }
	        model.addAttribute("num1", num1);
	        model.addAttribute("num2",num2);
	        model.addAttribute("operation", operation);
	        model.addAttribute("result",result);
	        return "result";
	    }
}
