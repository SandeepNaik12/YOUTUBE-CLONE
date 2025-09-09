package com.sandy.controller;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.sandy.entity.User;
import com.sandy.service.UserService;
import com.sandy.service.VideoLikesService;

@Controller
public class VideoLikesController {
		
		@Autowired
		private VideoLikesService videoLikesService;
		
		@Autowired
		private UserService userService;
		
		@PostMapping("/video_likes/{video_id}/toggle")
		@ResponseBody
		public Map<String,Object> likesToggle(@PathVariable Long video_id, Principal principal)
		{
			String name = principal.getName();
			User user = userService.findByEmail(name);
			Long user_id = (long) user.getId();
			
			boolean toggleLikes = videoLikesService.toggleLikes(video_id,user_id);
			Long countLikes = videoLikesService.countLikes(video_id);
			HashMap<String, Object> map = new HashMap<String,Object>();
			map.put("status", toggleLikes ? "Like" : "Unlike");
			map.put("count", countLikes);
			
			return map;
			
			
		}
}
