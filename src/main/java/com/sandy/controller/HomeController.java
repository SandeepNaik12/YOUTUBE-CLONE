package com.sandy.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.authentication.UserServiceBeanDefinitionParser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sandy.entity.Channel;
import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.service.ChannelService;
import com.sandy.service.UserService;
import com.sandy.service.VideoService;

@Controller
public class HomeController {
		
		@Autowired
		private VideoService videoService;
		
		
		
		
		@RequestMapping("/index")
		public String getHome(Model model, Principal principal)
		{
//			
			
			List<Video> allVideo = videoService.getAllVideo();
			model.addAttribute("videos", allVideo);
			model.addAttribute("css", "video");
			
			
			return "index";
		}
}
