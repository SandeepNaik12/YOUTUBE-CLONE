package com.sandy.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity

public class Channel {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		private String channelName;
		private String description;
		private String profileImageUrl;
		private String bannerImageUlr;
		
		private Long subscribersCount;
		private Long totalViews;
		
		private LocalDateTime createdAt =LocalDateTime.now();
		
		@OneToOne
		@JoinColumn(name="user_id",unique = true)
		private User user;
		
		@OneToMany(mappedBy = "channel", cascade = CascadeType.ALL)
		private List<Video> video;
		
		public Channel() {
			// TODO Auto-generated constructor stub
		}


		


		public Channel(Long id, String channelName, String description, String profileImageUrl, String bannerImageUlr,
				Long subscribersCount, Long totalViews, LocalDateTime createdAt, User user) {
			super();
			this.id = id;
			this.channelName = channelName;
			this.description = description;
			this.profileImageUrl = profileImageUrl;
			this.bannerImageUlr = bannerImageUlr;
			this.subscribersCount = subscribersCount;
			this.totalViews = totalViews;
			this.createdAt = createdAt;
			this.user = user;
		}





		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public String getChannelName() {
			return channelName;
		}


		public void setChannelName(String channelName) {
			this.channelName = channelName;
		}


		public String getDescription() {
			return description;
		}


		public void setDescription(String description) {
			this.description = description;
		}


		public String getProfileImageUrl() {
			return profileImageUrl;
		}


		public void setProfileImageUrl(String profileImageUrl) {
			this.profileImageUrl = profileImageUrl;
		}


		public String getBannerImageUlr() {
			return bannerImageUlr;
		}


		public void setBannerImageUlr(String bannerImageUlr) {
			this.bannerImageUlr = bannerImageUlr;
		}


		public Long getSubscribersCount() {
			return subscribersCount;
		}


		public void setSubscribersCount(Long subscribersCount) {
			this.subscribersCount = subscribersCount;
		}


		public Long getTotalViews() {
			return totalViews;
		}


		public void setTotalViews(Long totalViews) {
			this.totalViews = totalViews;
		}


		public LocalDateTime getCreatedAt() {
			return createdAt;
		}


		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}


		public User getUser() {
			return user;
		}



		public void setUser(User user) {
			this.user = user;
		}
		
		
		
		
}
