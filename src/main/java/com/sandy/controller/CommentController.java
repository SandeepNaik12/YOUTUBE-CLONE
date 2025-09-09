package com.sandy.controller;

import java.net.http.HttpClient.Redirect;
import java.security.Principal;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.sandy.entity.Comment;
import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.service.CommentService;
import com.sandy.service.UserService;
import com.sandy.service.VideoService;

@Controller
public class CommentController {
		
	
		private final VideoService videoService;
		
		private final UserService userService;
		
		private final CommentService commentService;
		
		public CommentController(VideoService videoService,UserService userService,CommentService commentService) {
			this.videoService=videoService;
			this.userService=userService;
			this.commentService=commentService;
		}
		
		@PostMapping("/comments/add")
		@ResponseBody
		public ResponseEntity<String> addComment( @RequestBody Map<String,String> data,Principal principal) {
			long video_id = Long.parseLong(data.get("videoId"));
			String text = data.get("content");
			
			Video video = videoService.getVideoById(video_id);
			
			
			String email = principal.getName();
			User user = userService.findByEmail(email);
			
			commentService.addComment(video,text,user);
			
			
			return ResponseEntity.ok("added successfully");
			
			
			
		}
}
