package com.sandy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.sandy.entity.ChannelSubscriber;

@Repository
public interface ChannelSubscriberRepo extends JpaRepository<ChannelSubscriber, Integer>{
		boolean existsByChannel_IdAndUser_Id(Long channelId,Long userId );
		void deleteByChannel_IdAndUser_Id(Long channelId,Long userId);
		Long countByChannelId(Long channelId);
		ChannelSubscriber findByChannel_IdAndUser_Id(Long channelId, Long userId);
}
