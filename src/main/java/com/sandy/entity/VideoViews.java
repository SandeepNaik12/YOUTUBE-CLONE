package com.sandy.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class VideoViews {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name="video_id")
	private Video video;
	
	private LocalDateTime viewedAt;
	
	public VideoViews() {
		// TODO Auto-generated constructor stub
	}
	
	

	public VideoViews(Long id, User user, Video video, LocalDateTime viewedAt) {
		super();
		this.id = id;
		this.user = user;
		this.video = video;
		this.viewedAt = viewedAt;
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

	public LocalDateTime getViewedAt() {
		return viewedAt;
	}

	public void setViewedAt(LocalDateTime viewedAt) {
		this.viewedAt = viewedAt;
	}



	@Override
	public String toString() {
		return "VideoViews [id=" + id + ", user=" + user + ", video=" + video + ", viewedAt=" + viewedAt + "]";
	}
	
	
	
}
