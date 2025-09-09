package com.sandy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sandy.entity.Video;

@Repository
public interface VideoRepo extends JpaRepository<Video, Integer>{
		Video findById(long id);

		List<Video> findByIdNot(long id);

}
