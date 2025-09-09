package com.sandy.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sandy.entity.Channel;
import com.sandy.repository.ChannelRepo;

@Component
public class ChannelService {
		
		@Autowired
		private ChannelRepo channelRepo;
		
		
		public void saveChannel(Channel channel)
		{
			channelRepo.save(channel);
		}

		public Channel getChannelById(Long channelId) {
			Channel channel =channelRepo.findChannelById(channelId);
			return channel;
			
			
		}
		
		public Channel getChannelByUserId(Long userId) {
			Channel channel = channelRepo.findChannelByUserId(userId);
			return channel;
		}
		
		
		
		
}
