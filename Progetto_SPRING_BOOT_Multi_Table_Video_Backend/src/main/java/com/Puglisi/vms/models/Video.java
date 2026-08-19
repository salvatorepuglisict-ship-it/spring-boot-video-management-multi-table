package com.Puglisi.vms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Videos")
public class Video {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //1
	@Column(name="videoID")
	private Integer id;
	
	@Column(name="title" , nullable= false , length=255)
	private String title;
	
	@Column(name="duration_minutes", nullable=false)
	private Integer durationMinutes;
	
	public enum Level {
        BEGINNER,
        INTERMEDIATE,
        SENIOR
    }

	@Enumerated(EnumType.STRING) // Indica a Hibernate che l'attributo è un enum
							     // e che nel DB deve essere salvato come String,
							     // es. Level.BEGINNER -> "BEGINNER"
	@Column(name="level" , nullable= false , length=50)
	private Level level;
	
	@ManyToOne(fetch = FetchType.LAZY) //3
	@JoinColumn(name="playlistRIF", nullable=false) //2
	private Playlist playlist;
	
	//Costruttore
	
	public Video() {}
	
	public Video(Integer id, String title, Integer durationMinutes, Level level, Playlist playlist) {
		super();
		this.id = id;
		this.title = title;
		this.durationMinutes = durationMinutes;
		this.level = level;
		this.playlist = playlist;
	}
	
	public Video(String title, Integer durationMinutes, Level level, Playlist playlist) {
		super();
		this.title = title;
		this.durationMinutes = durationMinutes;
		this.level = level;
		this.playlist = playlist;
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

	public Integer getDurationMinutes() {
		return durationMinutes;
	}

	public void setDurationMinutes(Integer durationMinutes) {
		this.durationMinutes = durationMinutes;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	public Playlist getPlaylist() {
		return playlist;
	}

	public void setPlaylist(Playlist playlist) {
		this.playlist = playlist;
	}

}

/*
1 = Il valore della chiave primaria non lo assegna JAVA, ma lo genera
automaticamente il DBMS con il meccanismo dell'auto_increment (IDENTITY).

2 = Foreign key

3 = Dalla parte di Video questa è una relazione Many to One
	(più video possono stare in una playlist)

	LAZY indica che la Playlist associata non viene caricata
    immediatamente insieme al Video, ma solo quando necessaria.
    Questo non risolve il problema del loop di serializzazione che
    si risolve con ...

	@JsonIdentityInfo(
		generator = ObjectIdGenerator.PropertyGenerator.class,
		property = "id")
		
	come annotazione della classe.

*/