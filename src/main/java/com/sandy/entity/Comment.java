package com.sandy.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Comment {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		private String text;
		
		private LocalDateTime createdAt=LocalDateTime.now();
		
		@ManyToOne
		@JoinColumn(name="video_id")
		private Video video;
		
		@ManyToOne
		@JoinColumn(name="user_id")
		private User user;
		
		
		public Comment() {
			// TODO Auto-generated constructor stub
		}


		public Comment(Long id, String text, LocalDateTime createdAt, Video video, User user) {
			super();
			this.id = id;
			this.text = text;
			this.createdAt = createdAt;
			this.video = video;
			this.user = user;
		}


		public Comment(Video video, String text, User user) {
			this.text = text;
			this.video = video;
			this.user = user;
		}


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public String getText() {
			return text;
		}


		public void setText(String text) {
			this.text = text;
		}


		public LocalDateTime getCreatedAt() {
			return createdAt;
		}


		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}


		public Video getVideo() {
			return video;
		}


		public void setVideo(Video video) {
			this.video = video;
		}


		public User getUser() {
			return user;
		}


		public void setUser(User user) {
			this.user = user;
		}


		@Override
		public String toString() {
			return "Comment [id=" + id + ", text=" + text + ", createdAt=" + createdAt + ", video=" + video + ", user="
					+ user + "]";
		}
		
		
}
