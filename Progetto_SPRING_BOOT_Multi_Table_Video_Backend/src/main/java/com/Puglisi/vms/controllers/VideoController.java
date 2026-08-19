package com.Puglisi.vms.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Puglisi.vms.dto.VideoRequest;
import com.Puglisi.vms.dto.VideoResponse;
import com.Puglisi.vms.services.VideoService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
	
	private final VideoService videoservice;
	
	public VideoController(VideoService videoservice) {
		this.videoservice=videoservice;
	}
	
	//Restituisce tutti i video
	@GetMapping()
	public ResponseEntity<List<VideoResponse>> getAllVideos() {
	    return ResponseEntity.ok(videoservice.findAllVideos());
	}
	
	// Restituisce un video in base all'id
    @GetMapping("/{id}")
    public ResponseEntity<?> getVideoById(@PathVariable Integer id) {

        try {

            return ResponseEntity.ok(
                    videoservice.findVideoById(id)
            );

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
	
	// Modifica un Video in base all'id
    @PutMapping("/{id}")
    public ResponseEntity<?> updateVideo(
            @PathVariable Integer id,
            @Valid @RequestBody VideoRequest request) {

        try {

            return ResponseEntity.ok(
                    videoservice.updateVideo(id, request)
            );

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
	
	// Cancella un video in base all'id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVideo(@PathVariable Integer id) {

        try {

            videoservice.deleteVideo(id);

            return ResponseEntity
                    .noContent()
                    .build();

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }


}
