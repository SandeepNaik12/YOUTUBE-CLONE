package com.sandy.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.sandy.entity.User;
import com.sandy.entity.Video;
import com.sandy.repository.VideoRepo;

@Component
public class VideoService {
		
		@Autowired
	    private Cloudinary cloudinary;
	
		@Autowired
		private VideoRepo videoRepo;

		public void uploadVideo(MultipartFile videoFile, MultipartFile thumbnailFile, String title,
				String description,User user) throws IOException {
			 Map videoUpload = cloudinary.uploader().upload(videoFile.getBytes(),
		                ObjectUtils.asMap("resource_type", "video"));
		        String videoUrl = videoUpload.get("secure_url").toString();
		        System.out.println(videoUrl);

		        // Upload thumbnail
		        Map thumbUpload = cloudinary.uploader().upload(thumbnailFile.getBytes(),
		                ObjectUtils.emptyMap());
		        String thumbnailUrl = thumbUpload.get("secure_url").toString();

		        // Save to DB
		        Video video = new Video();
		        video.setTitle(title);
		        video.setDescription(description);
		        video.setVideoUrl(videoUrl);
		        video.setThumnailUrl(thumbnailUrl);
		        video.setUploadTime(LocalDateTime.now());
		        video.setViews(0L);
		        video.setUploadedBy(user);
		        video.setChannel(user.getChannel());
		        videoRepo.save(video);
			
		}

		public List<Video> getAllVideo() {
			List<Video> videos = videoRepo.findAll();
			return videos;
			
		}

		public Video getVideoById(long id) {
			
			return videoRepo.findById(id);
		}

		public List<Video> findByIdNot(long id) {
			
			List<Video> byIdNot = videoRepo.findByIdNot(id);
			return byIdNot;
		}
		
		
}
