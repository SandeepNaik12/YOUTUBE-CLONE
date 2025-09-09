package com.sandy.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.sandy.entity.Comment;
import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.repository.CommentRepo;
@Component
public class CommentService {

	private final CommentRepo commentRepo;
	
			public CommentService(CommentRepo commentRepo) {
				this.commentRepo=commentRepo;
			}

			public void addComment(Video video, String text, User user) {
				
				Comment comment = new Comment(video,text,user);
				commentRepo.save(comment);
				
			}
			
			public List<Comment> getComments(Video video)
			{
				return commentRepo.findByVideo(video);
			}
}
