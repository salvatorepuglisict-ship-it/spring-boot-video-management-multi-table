package com.Puglisi.vms.mapper;

import com.Puglisi.vms.dto.VideoResponse;
import com.Puglisi.vms.models.Video;

public class VideoMapper {
	
	private VideoMapper() {} //trucchetto per non permettere di accedere alla classe
	
	//Si può accedere solo a questo metodo statico
	public static VideoResponse toVideoResponse(Video video) {
		return new VideoResponse(
				video.getId(),
				video.getTitle(),
				video.getDurationMinutes(),
				video.getLevel()
				);
	}
}
