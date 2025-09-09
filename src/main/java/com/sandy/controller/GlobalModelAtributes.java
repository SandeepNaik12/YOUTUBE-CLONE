package com.sandy.controller;

import java.security.Principal;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.sandy.entity.Channel;
import com.sandy.entity.User;
import com.sandy.service.ChannelService;
import com.sandy.service.UserService;

@ControllerAdvice
public class GlobalModelAtributes {

	private final ChannelService channelService;
	private final UserService userService;
	
	public GlobalModelAtributes(ChannelService channelService,UserService userService) {
		// TODO Auto-generated constructor stub
		this.channelService=channelService;
		this.userService=userService;
	}
	
	@ModelAttribute("channel")
	public Channel addChannelToModel(Principal principal) {
		if(principal==null)
		{
			return null;
		}
		User user = userService.findByEmail(principal.getName());
		if(user==null)
		{
			return null;
		}
		return channelService.getChannelByUserId((long) user.getId());
		
	}
}
