package com.Puglisi.vms.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Puglisi.vms.dto.PlaylistRequest;
import com.Puglisi.vms.dto.PlaylistResponse;
import com.Puglisi.vms.dto.VideoRequest;
import com.Puglisi.vms.dto.VideoResponse;
import com.Puglisi.vms.mapper.PlaylistMapper;
import com.Puglisi.vms.mapper.VideoMapper;
import com.Puglisi.vms.models.Playlist;
import com.Puglisi.vms.models.Video;
import com.Puglisi.vms.repositories.PlaylistRepository;
import com.Puglisi.vms.repositories.VideoRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class PlaylistService {

	//La repository una volta che è stata inizializzata non deve più essere modificata e per fare questo
	//dichiariamo la variabile playlistRepository final. E usiamo poi la dependency injection.
	private final PlaylistRepository playlistRepository;
	
	//Quando io chiedo informazioni su una Playlist è possibile che mi servirà anche la VideoRepository
	private final VideoRepository videoRepository;
	
	public PlaylistService(PlaylistRepository playlistRepository, VideoRepository videoRepository) {
		this.playlistRepository=playlistRepository;
		this.videoRepository=videoRepository;
	}
	
	//Metodi CRUD
	
	//Restituisci tutte le playlist
    @Transactional //1
	public List<PlaylistResponse> findAllPlaylist(){
		return playlistRepository.findAll()
				.stream()
				.map(PlaylistMapper::toPlaylistResponse)
				.toList();
	}
    
    //Restituisce una playlist in base all'id
    public PlaylistResponse findByPlaylistId(Integer id) {
    	
    	Playlist playlist = playlistRepository
    			.findById(id)
    			.orElseThrow(()->new EntityNotFoundException("Playlist not found!"));
    	
    	return PlaylistMapper.toPlaylistResponse(playlist);
   }
    
    //Restituisce i video di una Playlist in base all'id
  	@Transactional
  	public List<VideoResponse> findVideosByPlaylist(Integer playlistId) {

  	    Playlist playlist = playlistRepository
  		        .findById(playlistId)
  		        .orElseThrow(() ->
  		            new EntityNotFoundException("Playlist not found!"));
  		   
  	    return playlist.getVideos()
  		        .stream()
  		        .map(VideoMapper::toVideoResponse)
  		        .toList();
  		}
    
    //Crea una playlist
    public PlaylistResponse createPlaylist(PlaylistRequest request) {
    	//Request DTO → Entity.
    	Playlist pl = new Playlist();
    	pl.setTitle(request.title());
    	pl.setAuthor(request.author());
    	pl.setCategory(request.category());
    	
    	Playlist savedPlaylist = playlistRepository.save(pl);
    	
    	return PlaylistMapper.toPlaylistResponse(savedPlaylist);
    }
    
    //Per aggiungere video alla playlist ha senso delegarlo a questo controller perchè
    //il video deve appartenere a una Playlist
    @Transactional //1
    public VideoResponse addVideoToPlaylist(Integer playlistId,VideoRequest request) {
    	Playlist playlist = playlistRepository
    			.findById(playlistId) //Grazie a Jpa
    			.orElseThrow(()->new EntityNotFoundException("Playlist not found!")); 
    	
    	Video v = new Video();
    	v.setTitle(request.title());
    	v.setDurationMinutes(request.durationMinutes());
    	v.setLevel(request.level());
    	v.setPlaylist(playlist);
    	
    	Video savedVideo = videoRepository.save(v);
    	
    	return VideoMapper.toVideoResponse(savedVideo);
    	
    }
    
    //Modificare playlist a partire da un id
    @Transactional
    public PlaylistResponse updatePlaylist(
            Integer id,
            PlaylistRequest request) {

        Playlist playlist = playlistRepository
                .findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException("Playlist not found!"));

        playlist.setTitle(request.title());
        playlist.setAuthor(request.author());
        playlist.setCategory(request.category());

        Playlist savedPlaylist = playlistRepository.save(playlist);

        return PlaylistMapper.toPlaylistResponse(savedPlaylist);
    }
    
    //Cancellare una playlist in base all'id
    @Transactional
    public void deletePlaylist(Integer id) {

        Playlist playlist = playlistRepository
                .findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException("Playlist not found!"));

        playlistRepository.delete(playlist);
    }
    
    
    /*
     1= Transactional ha vari scopi: 
     
      -)Se qualcosa va storto, la transazione può essere annullata (rollback)
       	invece di lasciare l'operazione a metà (per es per modifiche e cancellazioni)
     
	        ENTRA nel metodo
	              ↓
			APRE / associa una transazione
			      ↓
			Hibernate lavora con un contesto di persistenza attivo
			      ↓
			esegue tutto il metodo
			      ↓
			se tutto va bene → COMMIT
			se c'è un errore → ROLLBACK
			      ↓
			FINE transazione
	  -)
     
     
     
		Se guardiamo la classe Playlist i videos sono stati dichiarati LAZY
		Quindi invece di :
	
	
		Playlist
		├── id = 1
		├── title = "Java per Principianti"
		├── author = "Marco Rossi"
		├── category = "Programmazione"
		└── videos
		    ├── Video 1
		    ├── Video 2
		    └── Video 3
		    
		 Avrò:
		 
		 Playlist
		├── id = 1
		├── title = "Java per Principianti"
		├── author = "Marco Rossi"
		├── category = "Programmazione"
		└── videos → NON ANCORA CARICATI
	
		Con @Transactional durante questo metodo, Hibernate resta in condizione di recuperarli quando serviranno.
	
	*/
}
