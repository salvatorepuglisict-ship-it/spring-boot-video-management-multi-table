package com.Puglisi.vms.dto;

import com.Puglisi.vms.models.Video.Level;

public record VideoResponse
       (
    		Integer id,
			String title,
			Integer durationMinutes,
			Level level
	   ) {};
/* 
  Stiamo creando i Response DTO, cioè gli oggetti che verranno restituiti 
  al client invece di restituire direttamente le Entity JPA.
  Quindi questo rappresenta la forma con cui un Video uscirà verso il client.
  Quindi invece di restituire direttamente un Video si restituisce VideoResponse.
  
  La cosa interessante è che non c'è la Playlist dentro VideoResponse.
  Preferiamo avere la lista nell'entità "contenitore".
  Questo evita proprio di restituire:
  
  Video
  └── Playlist
        └── Videos
              └── Playlist
                    └── ...
  e quindi di ottenere il problema della serializzazione ciclica.
                    
  Ma attenzione: questo non significa che Video non abbia una Playlist.
  È solamente il Response DTO che il professore ha deciso di non esporre in quella forma.        
  Ricorda infatti che un DTO non è obbligato a essere la copia dell'Entity.
  Anzi, è proprio uno dei suoi scopi:
  "Il DTO decide quali dati dell'Entity voglio esporre al client"
                    
  Quindi il JSON potrebbe essere:
  
  {
	  "id": 10,
	  "title": "Introduzione a Spring Boot",
	  "durationMinutes": 20,
	  "level": "BEGINNER"
  }
  
 */
	   
	   
	   
	   
