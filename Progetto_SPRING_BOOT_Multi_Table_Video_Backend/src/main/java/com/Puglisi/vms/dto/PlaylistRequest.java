package com.Puglisi.vms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//Quello che l'utente dovrà inserire/trasferire verso il S. (Controller)
public record PlaylistRequest(
		
		//Non c'è l'id viene generato dal database, quindi il client non deve fornirlo.
		//Non c'è List<VideoRequest> videos perché quando il client crea una Playlist, 
		//decido che si deve creare solo la Playlist.
		//I video potranno essere aggiunti successivamente, tramite operazioni dedicate ai Video.
		
		//PS:
		//NotBlank si usa per le stringhe
		//NotNul si usa per gli interi
		
		@NotBlank(message="Title cannot be null") //Questo posso farlo grazie a jakarata validation
		@Size(max=255, message ="Title too long, max 255")
		String title,
		
		@NotBlank(message="Author cannot be null") 
		@Size(max=255, message ="Author too long, max 255")
		String author,
		
		@NotBlank(message="Category cannot be null") //Questo posso farlo grazie a jakarata validation
		@Size(max=255, message ="Category too long, max 255")
		String category

		) {};
