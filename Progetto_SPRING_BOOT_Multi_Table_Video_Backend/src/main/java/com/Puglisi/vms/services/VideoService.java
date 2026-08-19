package com.Puglisi.vms.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Puglisi.vms.dto.VideoRequest;
import com.Puglisi.vms.dto.VideoResponse;
import com.Puglisi.vms.mapper.VideoMapper;
import com.Puglisi.vms.models.Playlist;
import com.Puglisi.vms.models.Video;
import com.Puglisi.vms.repositories.PlaylistRepository;
import com.Puglisi.vms.repositories.VideoRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class VideoService {

	//La repository una volta che è stata inizializzata non deve più essere modificata e per fare questo
	//dichiariamo la variabile videoRepository final. E usiamo poi la dependency injection.	
	private final VideoRepository videoRepository;
	
	//Quando io chiedo informazioni su una VideoRepository è possibile che mi servirà anche la Playlist
	private final PlaylistRepository playlistRepository; //Non sfruttato nel mio caso
	
	public VideoService(VideoRepository videoRepository,PlaylistRepository playlistRepository) {
		this.videoRepository=videoRepository;
		this.playlistRepository=playlistRepository;
	}
	
	//Restituisce tutti i video
	@Transactional
	public List<VideoResponse> findAllVideos() {

	    return videoRepository.findAll()
	            .stream()
	            .map(VideoMapper::toVideoResponse)
	            .toList();
	}
	
	//Restituisce un video in base all'id
	public VideoResponse findVideoById(Integer id) {

	    Video video = videoRepository
	            .findById(id)
	            .orElseThrow(() ->
	                new EntityNotFoundException("Video not found!"));

	    return VideoMapper.toVideoResponse(video);
	}
	
	//Modifica un Video in base all'id
	@Transactional
	public VideoResponse updateVideo(
	        Integer id,
	        VideoRequest request) {

	    Video video = videoRepository
	            .findById(id)
	            .orElseThrow(() ->
	                new EntityNotFoundException("Video not found!"));

	    video.setTitle(request.title());
	    video.setDurationMinutes(request.durationMinutes());
	    video.setLevel(request.level());

	    Video savedVideo = videoRepository.save(video);

	    return VideoMapper.toVideoResponse(savedVideo);
	}
	
	//Cancella un video in base all'id
	@Transactional
	public void deleteVideo(Integer id) {

	    Video video = videoRepository
	            .findById(id)
	            .orElseThrow(() ->
	                new EntityNotFoundException("Video not found!"));

	    videoRepository.delete(video);
	}
	
	
}
