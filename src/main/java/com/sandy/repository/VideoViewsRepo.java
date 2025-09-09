package com.sandy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.entity.VideoViews;

@Repository
public interface VideoViewsRepo extends JpaRepository<VideoViews, Integer>{

	boolean existsByVideoAndUser(Video video, User user);
	
	Long countByVideo(Video video);
	
}
