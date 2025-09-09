package com.sandy.controller;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.sandy.entity.Comment;
import com.sandy.entity.User;
import com.sandy.entity.Video;

import com.sandy.service.ChannelSubscriberService;
import com.sandy.service.CommentService;
import com.sandy.service.UserService;
import com.sandy.service.VideoLikesService;
import com.sandy.service.VideoService;
import com.sandy.service.VideoViewsService;

@Controller
public class VideoController {
		
		@Autowired
		private UserService userService;
	
		@Autowired
		private VideoService videoService;
		
		@Autowired
		private ChannelSubscriberService channelSubscriberService;
		
		@Autowired
		private VideoLikesService videoLikesService;
		
		@Autowired
		private VideoViewsService videoViewsService;
		
		@Autowired
		private CommentService commentService;
		
		@GetMapping("/uploadVideo")
		public String getVideo()
		{
			return "Video";
		}
		
		@PostMapping("/uploadVideo")
		public String handleVideo(@RequestParam("videoFile") MultipartFile videoFile,
									@RequestParam("thumbnailFile") MultipartFile thumbnailFile,
									@RequestParam("title") String title,
									@RequestParam("description") String description,
									Principal principal) throws IOException {
			if(principal==null)
			{
				return "redirect:/login";
			}
			
			User user = userService.findByEmail(principal.getName());
			videoService.uploadVideo(videoFile,thumbnailFile,title,description,user);
			return "redirect:/index";
			
			
		}
		
		@GetMapping("/videos/{id}")
		public String  getVideoById(@PathVariable long id,Principal principal, Model model)
		{
			 Video videoById = videoService.getVideoById(id);
			 model.addAttribute("video",videoById);
			 model.addAttribute("css", "watchVideo");
			 
////			 setteing subscriber details
			 String name = principal.getName();
			 User user = userService.findByEmail(name);
			 Long user_id = (long) user.getId();
			 boolean subscribed = channelSubscriberService.checkSubscription(videoById.getChannel().getId(),user_id);
			 model.addAttribute("subscribed", subscribed);
			 
			 
// likes updating
			 boolean checkLikes = videoLikesService.checkLikes(id,user_id);
			 model.addAttribute("checklikes", checkLikes);
			 
			 
// views setting
			 boolean checkViews=videoViewsService.existsViews(videoById, user);
			 model.addAttribute("checkViews", checkViews);
			 
//recommended videos
			 List<Video> recommendedVideos = videoService.findByIdNot(id);
			 model.addAttribute("recommendedVideos", recommendedVideos);

//			 comments displaying
			 List<Comment> comments = commentService.getComments(videoById);
			 model.addAttribute("comments", comments);
			 	
			 return "watchVideo";
		}
}
