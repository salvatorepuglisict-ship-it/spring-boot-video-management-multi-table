package com.Puglisi.vms.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Puglisi.vms.dto.PlaylistRequest;
import com.Puglisi.vms.dto.PlaylistResponse;
import com.Puglisi.vms.dto.VideoRequest;
import com.Puglisi.vms.services.PlaylistService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {
	
	private final PlaylistService playlistService;
	
	public PlaylistController(PlaylistService playlistService) {
		this.playlistService=playlistService;
	}
	
	//Restituisci tutte le playlist
	@GetMapping()
	public ResponseEntity<List<PlaylistResponse>> getAllPlaylists(){
		return ResponseEntity.ok(playlistService.findAllPlaylist());
	}
	
	// Restituisce una playlist in base all'id
    @GetMapping("/{id}")
    public ResponseEntity<?> getPlaylistById(@PathVariable Integer id) {

        try {

            return ResponseEntity.ok(
                    playlistService.findByPlaylistId(id)
            );

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
	
    // Restituisce i video di una Playlist in base all'id
    @GetMapping("/{id}/videos")
    public ResponseEntity<?> getVideosOfPlaylist(
            @PathVariable Integer id) {

        try {

            return ResponseEntity.ok(
                    playlistService.findVideosByPlaylist(id)
            );

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

	//Inserisci una playlist
	@PostMapping()
	public ResponseEntity<PlaylistResponse> createPlaylist(@Valid @RequestBody PlaylistRequest request){//1
		return ResponseEntity.status(HttpStatus.CREATED).body(playlistService.createPlaylist(request));
	}
	
	// Inserisce un video in una playlist
    @PostMapping("/{id}/videos")
    public ResponseEntity<?> addVideoToPlaylist(
            @PathVariable Integer id,
            @Valid @RequestBody VideoRequest request) {

        try {

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(
                            playlistService.addVideoToPlaylist(id, request)
                    );

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // Modifica playlist a partire da un id
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePlaylist(
            @PathVariable Integer id,
            @Valid @RequestBody PlaylistRequest request) {

        try {

            return ResponseEntity.ok(
                    playlistService.updatePlaylist(id, request)
            );

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
	
	
    // Cancella una playlist in base all'id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePlaylist(
            @PathVariable Integer id) {

        try {

            playlistService.deletePlaylist(id);

            return ResponseEntity
                    .noContent()
                    .build();

        } catch (EntityNotFoundException e) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
	
	//1 = Affinchè si rispettino i vincoli di PlaylistRequest metto @Valid

}
