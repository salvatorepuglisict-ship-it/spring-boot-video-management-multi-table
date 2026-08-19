package com.Puglisi.vms.dto;

import com.Puglisi.vms.models.Video.Level;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

//Quello che l'utente dovrà inserire/trasferire verso il S. (Controller)
public record VideoRequest(
		
		//Non c'è l'id viene generato dal database, quindi il client non deve fornirlo.
		//Non c'è Playlist playlist perché quando il client crea un Video, 
		//decido che si deve creare solo il Video.
		//La playlist di appartenenza potranno essere aggiunta successivamente,
		//l'informazione arriverà in un altro modo, tipicamente attraverso l'URL.
		
		//NotBlank si usa per le stringhe
		//NotNul si usa per gli interi
		
		@NotBlank(message="Title cannot be null") //Questo posso farlo grazie a jakarata validation
		@Size(max=255, message ="Title too long, max 255")
		String title,
		
		@NotNull(message="Duration cannot be null")
		@Min(value=1, message="Duration too low")
		Integer durationMinutes,
		
		@NotNull(message="Level cannot be null, max 255") 
		Level level

		) {};
