package com.sandy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sandy.entity.User;
import com.sandy.service.UserService;

@Controller
public class UserController {
		
		
		@Autowired
		private UserService userService;
		
		@Autowired
		private PasswordEncoder passwordEncoder;
	
//		@RequestMapping("/")
//		public String home()
//		{
//			return "index";
//		}
		
		@GetMapping("/register")
		public String registerForm(Model  model)
		{
			model.addAttribute("user", new User());
			return "register";
		}
		
		@PostMapping("/register")
		public String register(@ModelAttribute User user)
		{
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			userService.addUser(user);
			return "redirect:/login";
		}
		
		@GetMapping("/login")
		public String login()
		{
			return "login";
		}
}
