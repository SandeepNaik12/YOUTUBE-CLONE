package com.sandy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sandy.entity.Channel;
import com.sandy.entity.User;
import com.sandy.repository.ChannelRepo;
import com.sandy.repository.UserRepo;

@Component
public class UserService {
		
		@Autowired
		private UserRepo userRepo;

		@Autowired
		private ChannelRepo channelRepo;
		
		public User addUser(User user) {
			User user2 = userRepo.save(user);
			
//			creating channel by default
			Channel channel = new Channel();
			channel.setChannelName(user2.getUsername());
			channel.setDescription("welcoe to my channel");
			channel.setProfileImageUrl("/images/channel-profile-image.png");
			channel.setBannerImageUlr("/images/channel-banner-image.jpg");
			channel.setSubscribersCount((long) 0);
			channel.setTotalViews((long) 0);
			channel.setUser(user2);
			
			channelRepo.save(channel);
			
			return user;
		}
		
		public User findByEmail(String username)
		{
			return userRepo.findByEmail(username);
		}
}
