package com.Puglisi.vms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Puglisi.vms.models.Video;

public interface VideoRepository extends JpaRepository<Video, Integer> {
	
}
