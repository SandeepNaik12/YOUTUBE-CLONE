package com.sandy.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.entity.VideoViews;
import com.sandy.repository.VideoRepo;
import com.sandy.repository.VideoViewsRepo;

@Component
public class VideoViewsService {

	@Autowired
	private VideoRepo videoRepo;
	
	@Autowired
	private VideoViewsRepo videoViewsRepo;
	
	public void addViews(Video video, User user) {
		boolean already = videoViewsRepo.existsByVideoAndUser(video,user);
		if(!already)
		{
			VideoViews videoViews = new VideoViews();
			videoViews.setUser(user);
			videoViews.setVideo(video);
			videoViews.setViewedAt(LocalDateTime.now());
			videoViewsRepo.save(videoViews);
			
			video.setViews(video.getViews()+1);
			videoRepo.save(video);
			
		}
	}

	public Long countUniqueViews(Video video) {
		Long uniqueViews = videoViewsRepo.countByVideo(video);
		return uniqueViews;
	}
	
	public boolean existsViews(Video video,User user)
	{
		boolean existsByVideoAndUser = videoViewsRepo.existsByVideoAndUser(video, user);
		return existsByVideoAndUser;
	}
}
