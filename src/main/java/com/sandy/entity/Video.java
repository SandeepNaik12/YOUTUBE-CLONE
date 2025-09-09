package com.sandy.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Video {
			
			@Id
			@GeneratedValue(strategy = GenerationType.IDENTITY)
			private int id;
			private String title;
			private String description;
			private String thumnailUrl;
			private String videoUrl;
			private LocalDateTime uploadTime;
			
			@Column(nullable = false)
			private long views;
			
			@Column(nullable = false)
			private Long likes=0L;
			
			@ManyToOne
			@JoinColumn(name="user_id")
			private User uploadedBy;
			
			@ManyToOne
			@JoinColumn(name="chanel_id")
			private Channel channel;
			
			
			public Video() {
				// TODO Auto-generated constructor stub
			}
			
			
			
			



			public Video(int id, String title, String description, String thumnailUrl, String videoUrl,
					LocalDateTime uploadTime, long views, Long likes, User uploadedBy, Channel channel) {
				super();
				this.id = id;
				this.title = title;
				this.description = description;
				this.thumnailUrl = thumnailUrl;
				this.videoUrl = videoUrl;
				this.uploadTime = uploadTime;
				this.views = views;
				this.likes = likes;
				this.uploadedBy = uploadedBy;
				this.channel = channel;
			}







			public String getVideoUrl() {
				return videoUrl;
			}

			public void setVideoUrl(String videoUrl) {
				this.videoUrl = videoUrl;
			}

			public User getUploadedBy() {
				return uploadedBy;
			}

			public void setUploadedBy(User uploadedBy) {
				this.uploadedBy = uploadedBy;
			}


		

			public int getId() {
				return id;
			}

			public void setId(int id) {
				this.id = id;
			}

			public String getTitle() {
				return title;
			}

			public void setTitle(String title) {
				this.title = title;
			}

			public String getDescription() {
				return description;
			}

			public void setDescription(String description) {
				this.description = description;
			}

			public String getThumnailUrl() {
				return thumnailUrl;
			}

			public void setThumnailUrl(String thumnailUrl) {
				this.thumnailUrl = thumnailUrl;
			}

			public LocalDateTime getUploadTime() {
				return uploadTime;
			}

			public void setUploadTime(LocalDateTime uploadTime) {
				this.uploadTime = uploadTime;
			}

			public long getViews() {
				return views;
			}

			public void setViews(long views) {
				this.views = views;
			}

			
			
			
			public Channel getChannel() {
				return channel;
			}



			public void setChannel(Channel channel) {
				this.channel = channel;
			}

			

			public Long getLikes() {
				return likes;
			}







			public void setLikes(Long likes) {
				this.likes = likes;
			}







			@Override
			public String toString() {
				return "Video [id=" + id + ", title=" + title + ", description=" + description + ", thumnailUrl="
						+ thumnailUrl + ", videoUrl=" + videoUrl + ", uploadTime=" + uploadTime + ", views=" + views
						+ ", uploadedBy=" + uploadedBy + "]";
			}

		
			
			
}
