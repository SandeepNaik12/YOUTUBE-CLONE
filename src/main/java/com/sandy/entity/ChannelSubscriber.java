package com.sandy.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="channel_subsriber",uniqueConstraints = @UniqueConstraint(columnNames = {"channel_id","user_id"}))
public class ChannelSubscriber {
			
			@Id
			@GeneratedValue(strategy = GenerationType.IDENTITY)
			private Long id;
			
			@ManyToOne(fetch = FetchType.LAZY)
			@JoinColumn(name="channel_id" ,nullable = false)
			private Channel channel;
			
			@ManyToOne(fetch = FetchType.LAZY)
			@JoinColumn(name="user_id",nullable=false)
			private User user;
			
			private LocalDateTime subscribedat;

			public ChannelSubscriber() {
				// TODO Auto-generated constructor stub
			}
			
			public ChannelSubscriber(Long id, Channel channel, User user, LocalDateTime subscribedat) {
				super();
				this.id = id;
				this.channel = channel;
				this.user = user;
				this.subscribedat = subscribedat;
			}

			public Long getId() {
				return id;
			}

			public void setId(Long id) {
				this.id = id;
			}

			public Channel getChannel() {
				return channel;
			}

			public void setChannel(Channel channel) {
				this.channel = channel;
			}

			public User getUser() {
				return user;
			}

			public void setUser(User user) {
				this.user = user;
			}

			public LocalDateTime getSubscribedat() {
				return subscribedat;
			}

			public void setSubscribedat(LocalDateTime subscribedat) {
				this.subscribedat = subscribedat;
			}
			
			
			
			
			
			
}
