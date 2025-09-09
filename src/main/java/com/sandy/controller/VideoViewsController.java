package com.sandy.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;

import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.service.UserService;
import com.sandy.service.VideoService;
import com.sandy.service.VideoViewsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class VideoViewsController {
		
		@Autowired
		private VideoViewsService videoViewsService;
		
		@Autowired
		private UserService userService;
		
		@Autowired
		private VideoService videoService;
		
		@PostMapping("views/{video_id}/add")
		@ResponseBody
		public String addView(@PathVariable Long video_id,Principal principal)
		{
			Video video = videoService.getVideoById(video_id);
			
			String name = principal.getName();
			User user = userService.findByEmail(name);
			
			videoViewsService.addViews(video,user);
			
			Long uniqueViews = videoViewsService.countUniqueViews(video);
			return String.valueOf(uniqueViews);
		}
		
		
}
