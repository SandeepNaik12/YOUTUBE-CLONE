package com.sandy.controller;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.sandy.entity.User;
import com.sandy.security.MyUserDetailsService;
import com.sandy.service.ChannelService;
import com.sandy.service.ChannelSubscriberService;
import com.sandy.service.UserService;

@Controller
public class ChannelSubscriberController {
		
		@Autowired
		private ChannelService channelService;
	
		@Autowired
		private ChannelSubscriberService channelSubscriberService;
		
		@Autowired
		private UserService userService;
		
		@PostMapping("/subscribe/{channelId}/toggle")
		@ResponseBody
		public Map<String,Object> toggleSubscription(@PathVariable Long channelId, Principal principal)
		{
			String name = principal.getName();
			User user = userService.findByEmail(name);
			Long user_id = (long) user.getId();
			
			
			
			
			boolean issubscribed = channelSubscriberService.toggleSubscription(channelId,user_id);
			
			Long subscribersCount = channelSubscriberService.getSubscribersCount(channelId);
			Map<String, Object> map = new HashMap<String,Object>();
			
			map.put("status", issubscribed? "subscribed" : "unsubscribed");
			map.put("count", subscribersCount);
			return map;
			
		}
}
