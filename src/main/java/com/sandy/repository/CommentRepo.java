package com.sandy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sandy.entity.Channel;
import com.sandy.entity.Comment;
import com.sandy.entity.Video;

@Repository
public interface CommentRepo extends JpaRepository<Comment, Long>{
		List<Comment> findByVideo(Video video);
}
