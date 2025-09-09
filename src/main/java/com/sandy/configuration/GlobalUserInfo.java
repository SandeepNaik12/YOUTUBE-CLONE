package com.sandy.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.sandy.entity.User;
import com.sandy.repository.UserRepo;

@ControllerAdvice
public class GlobalUserInfo {
	
	
		@Autowired
		private UserRepo userRepository;

		
		@ModelAttribute
		public void addUserDetails(Model model, @AuthenticationPrincipal  UserDetails userDetails)
		{
			if(userDetails!=null)
			{
				String email = userDetails.getUsername();
				User user = userRepository.findByEmail(email);
				model.addAttribute("loggedInUsername", user.getUsername());
			}
		}
}
