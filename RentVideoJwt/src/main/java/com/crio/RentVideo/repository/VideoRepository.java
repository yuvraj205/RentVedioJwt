package com.crio.RentVideo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.RentVideo.model.Video;

public interface VideoRepository extends JpaRepository<Video, Long>{

	List<Video> findByAvailableTrue();
}
