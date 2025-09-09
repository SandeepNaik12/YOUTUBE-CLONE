package com.sandy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sandy.entity.VideoLikes;

@Repository
public interface VideoLikesRepo extends JpaRepository<VideoLikes, Integer>{

	boolean existsByVideo_IdAndUser_Id(Long videoId, Long userId);

	void deleteByVideo_IdAndUser_Id(Long video_id, Long user_id);

}
