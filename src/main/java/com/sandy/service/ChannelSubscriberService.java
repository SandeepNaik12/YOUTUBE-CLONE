package com.sandy.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.sandy.entity.Channel;
import com.sandy.entity.ChannelSubscriber;
import com.sandy.entity.User;
import com.sandy.repository.ChannelRepo;
import com.sandy.repository.ChannelSubscriberRepo;
import com.sandy.repository.UserRepo;

@Component
public class ChannelSubscriberService {
	@Autowired
	private UserRepo  userRepo;
	
	@Autowired
	private ChannelRepo channelRepo;
	
	@Autowired
	private ChannelSubscriberRepo channelSubscriberRepo;
	
	public boolean checkSubscription(Long channelId, Long user_id)
	{
		boolean already = channelSubscriberRepo.existsByChannel_IdAndUser_Id(channelId, user_id);
		return already;
		
	}
	
	 @Transactional 
	public boolean toggleSubscription(Long channelId, Long user_id) {
		boolean already = channelSubscriberRepo.existsByChannel_IdAndUser_Id(channelId, user_id);
		Channel channel = channelRepo.findChannelById(channelId);
		if(already)
		{
			channelSubscriberRepo.deleteByChannel_IdAndUser_Id(channelId, user_id);
			channel.setSubscribersCount(channel.getSubscribersCount()-1);
			channelRepo.save(channel);
			
			return false;
		}
		else
		{
			User user = userRepo.findById(user_id);
			
			ChannelSubscriber channelSubscriber = new ChannelSubscriber();
			channelSubscriber.setChannel(channel);
			channelSubscriber.setUser(user);
			channelSubscriber.setSubscribedat(LocalDateTime.now());
			channelSubscriberRepo.save(channelSubscriber);
			channel.setSubscribersCount(channel.getSubscribersCount()+1);
			channelRepo.save(channel);
			
			return true;
			
		}
		
		
	}

	public Long  getSubscribersCount(Long channelId) {
		Channel channel = channelRepo.findChannelById(channelId);
		Long subscribersCount = channel.getSubscribersCount();
		return subscribersCount;
		
		
	}
			
}
