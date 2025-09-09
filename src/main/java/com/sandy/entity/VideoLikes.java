package com.sandy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class VideoLikes {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		@ManyToOne
		@JoinColumn(name="user_id")
		private User user;
		
		@ManyToOne
		@JoinColumn(name="video_id")
		private Video video;
		
		public VideoLikes() {
			// TODO Auto-generated constructor stub
		}

		public VideoLikes(Long id, User user, Video video) {
			super();
			this.id = id;
			this.user = user;
			this.video = video;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public User getUser() {
			return user;
		}

		public void setUser(User user) {
			this.user = user;
		}

		public Video getVideo() {
			return video;
		}

		public void setVideo(Video video) {
			this.video = video;
		}

		@Override
		public String toString() {
			return "VideoLikes [id=" + id + ", user=" + user + ", video=" + video + "]";
		}
		
		
		
		
}
