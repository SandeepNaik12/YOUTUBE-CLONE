package com.sandy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.sandy.entity.Channel;
import com.sandy.service.ChannelService;

@Controller
public class ChannelController {
		
		@Autowired
		private ChannelService channelService;
	
		@PostMapping("/subscribe/{channelId}")
		@ResponseBody
		public String subscribe(@PathVariable Long channelId)
		{
			Channel channel = channelService.getChannelById(channelId);
			if(channel!=null)
			{
				channel.setSubscribersCount(channel.getSubscribersCount()+1);
				channelService.saveChannel(channel);
				System.out.println(channel);
				return String.valueOf(channel.getSubscribersCount());
			}
			return "error";
		}
}
