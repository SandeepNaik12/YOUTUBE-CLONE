package com.sandy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sandy.entity.Channel;

@Repository
public interface ChannelRepo extends JpaRepository<Channel, Long>{
		Channel findChannelById(Long id);
		Channel findChannelByUserId(Long id);
}
