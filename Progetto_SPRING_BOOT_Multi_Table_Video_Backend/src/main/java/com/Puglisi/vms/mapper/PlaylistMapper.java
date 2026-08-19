package com.Puglisi.vms.mapper;
import java.util.List;

import com.Puglisi.vms.dto.PlaylistResponse;
import com.Puglisi.vms.dto.VideoResponse;
import com.Puglisi.vms.models.Playlist;

public class PlaylistMapper {
	
	private PlaylistMapper() {}//trucchetto per non permettere di accedere alla classe
	
	public static PlaylistResponse toPlaylistResponse(Playlist playlist) {
		
		List<VideoResponse> videos = playlist.getVideos() //restituisce però dei Video, mi servono VideoResponse
				.stream() //prendo OGNI singolo elemento tramite stream
				.map(VideoMapper::toVideoResponse) //e gli applico una funzione (la funzione toResponse di VideoMapper)
												   //che restituisce VideoResponse ed è equivalente a : 
												   //.map(video -> VideoMapper.toVideoResponse(video))
				.toList(); //e poi converti tutto in una lista, lista di VideoResponse
		
		return new PlaylistResponse(
				playlist.getId(),
				playlist.getTitle(),
				playlist.getAuthor(),
				playlist.getCategory(),
				videos
				);
	}
}
