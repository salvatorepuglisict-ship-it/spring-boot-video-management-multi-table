package com.Puglisi.vms.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Playlists")
public class Playlist {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //1
	@Column(name="playlistID")
	private Integer id;
	
	@Column(name="title" , nullable= false , length=255)
	private String title;
	
	@Column(name="author", nullable= false , length=255)
	private String author;
	
	@Column(name="category", nullable= false , length=255)
	private String category;
	
	@OneToMany(mappedBy = "playlist", //2
			cascade = CascadeType.REMOVE, //*Non messo dal prof
			fetch = FetchType.LAZY)
	private List<Video> videos = new ArrayList<>();
	
	//Costruttori
	
	public Playlist() {}

	public Playlist(Integer id, String title, String author, String category, List<Video> videos) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.category = category;
		this.videos = videos;
	}

	public Playlist(String title, String author, String category, List<Video> videos) {
		super();
		this.title = title;
		this.author = author;
		this.category = category;
		this.videos = videos;
	}
	
	//Getters and Setters

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public List<Video> getVideos() {
		return videos;
	}

	public void setVideos(List<Video> videos) {
		this.videos = videos;
	}

}

/*
1 = Il valore della chiave primaria non lo assegna JAVA, ma lo genera
automaticamente il DBMS con il meccanismo dell'auto_increment (IDENTITY).

2 =
Playlist è in relazione One to Many con Video 
(se leggiamo la relazione a partire dalla classe Playlist)

A questo punto però non basta specificare solo il tipo di relazione,
dobbiamo anche dire a chi si riferisce la relazione: a "playlist" (che è di tipo Playlist)

Quando viene eliminata una Playlist, Hibernate elimina a cascata
anche i Video ad essa associati.
Questo crea una dipendenza nel ciclo di vita tra Playlist e Video,
avvicinando la relazione al concetto UML di COMPOSIZIONE,
piuttosto che di AGGREGAZIONE, dove le entità hanno un ciclo
di vita maggiormente indipendente.
*Però in MySQL abbiamo ON DELETE CASCADE,quindi 
anche se il prof non ha messo ON DELETE CASCADE nell'entity io lo metto per coerenza

Inoltre quando carico una Playlist non mi voglio portare dietro anche l'elenco dei suoi Video
e questo lo faccio con fetch = FetchType.LAZY 

Quindi invece di:

Playlist
├── id = 1
├── title = "Java per Principianti"
├── author = "Marco Rossi"
├── category = "Programmazione"
└── videos
    ├── Video 1
    ├── Video 2
    └── Video 3
    
 Voglio:
 
 Playlist
├── id = 1
├── title = "Java per Principianti"
├── author = "Marco Rossi"
├── category = "Programmazione"
└── videos → NON ANCORA CARICATI

*/