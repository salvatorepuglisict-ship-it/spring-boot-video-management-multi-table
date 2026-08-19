package com.Puglisi.vms.dto;

import java.util.List;

public record PlaylistResponse
		(
				Integer id,
				String title,
				String author,
				String category,
				List<VideoResponse> videos
		)
{};

/* 
Stiamo creando i Response DTO, cioè gli oggetti che verranno restituiti 
al client invece di restituire direttamente le Entity JPA.
Quindi questo rappresenta la forma con cui un Playlist uscirà verso il client.
Quindi invece di restituire direttamente un Playlist si restituisce PlaylistResponse.

Quindi la risposta potrebbe diventare:

{
  "id": 2,
  "title": "Spring Boot",
  "author": "Luca Bianchi",
  "category": "Web Development",
  "videos": [
    {
      "id": 4,
      "title": "Introduzione a Spring Boot",
      "durationMinutes": 20,
      "level": "BEGINNER"
    },
    {
      "id": 5,
      "title": "Creare un REST Controller",
      "durationMinutes": 30,
      "level": "INTERMEDIATE"
    }
  ]
}

*/
	   
