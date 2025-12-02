package com.portofolio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.portofolio.entity.User;
import com.portofolio.service.UserService;

@Controller
public class RegisterController 
{
	@Autowired
	private UserService userService;

	
	@GetMapping("/register")
	public String getRegistrationPage()
	{
		return "register";
	}
	
	
	@PostMapping("/register")
	public String registerData(@ModelAttribute("user") User user)
	{
		Boolean status=userService.insertUser(user);
		
		if(status)
		{
			return "success";
		}
		return "failure";
	}
}
