package com.sandy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.entity.VideoLikes;
import com.sandy.repository.UserRepo;
import com.sandy.repository.VideoLikesRepo;
import com.sandy.repository.VideoRepo;

@Component
public class VideoLikesService {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private VideoRepo videoRepo;
	
	@Autowired
	private VideoLikesRepo videoLikesRepo;
	
	public boolean checkLikes(long id, Long user_id) {
		boolean already = videoLikesRepo.existsByVideo_IdAndUser_Id(id, user_id);
		return already;
		
	}

	@Transactional
	public boolean toggleLikes(Long video_id, Long user_id) {
		boolean already = videoLikesRepo.existsByVideo_IdAndUser_Id(video_id, user_id);
		Video video = videoRepo.findById(video_id);
		if(already)
		{
			videoLikesRepo.deleteByVideo_IdAndUser_Id(video_id,user_id);
			video.setLikes(video.getLikes()-1);
			videoRepo.save(video);
			return false;
		}else
		{
			User user = userRepo.findById(user_id);
			
			VideoLikes likes = new VideoLikes();
			likes.setUser(user);
			likes.setVideo(video);
			videoLikesRepo.save(likes);
			video.setLikes(video.getLikes()+1);
			videoRepo.save(video);
			return true;
			
		}
		
	}

	public Long countLikes(Long video_id) {
		Video video = videoRepo.findById(video_id);
		return video.getLikes();
		
	}

}
