# Video Management System

Progetto didattico full-stack sviluppato per approfondire la realizzazione di API REST con **Spring Boot** e la gestione di un database relazionale **multi-tabella**.

L'applicazione permette di gestire **playlist** e **video**, modellando una relazione **One-to-Many / Many-to-One** tra le due entità.

## Struttura del progetto

Il repository è suddiviso in due parti:

- `Progetto_SPRING_BOOT_Multi_Table_Video_Backend`  
  Backend sviluppato con Spring Boot.

- `Progetto_SPRING_BOOT_Multi_Table_Video_Easy_Frontend`  
  Semplice frontend sviluppato con HTML, CSS e JavaScript per interagire con le API REST.

## Backend

Il backend utilizza:

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven

L'applicazione è organizzata utilizzando una struttura a livelli:

- **Controller** – gestione delle richieste HTTP
- **Service** – logica applicativa
- **Repository** – accesso al database tramite Spring Data JPA
- **Model/Entity** – rappresentazione delle entità del database
- **DTO** – oggetti utilizzati per lo scambio dei dati
- **Mapper** – conversione tra Entity e DTO

## Modello dei dati

Il database è composto principalmente da due entità:

### Playlist

Una playlist contiene informazioni come:

- ID
- titolo
- autore
- categoria

### Video

Un video contiene informazioni come:

- ID
- titolo
- durata
- livello
- playlist di appartenenza

Tra `Playlist` e `Video` è presente una relazione:

`Playlist 1 ---- N Video`

Una playlist può quindi contenere più video, mentre ogni video appartiene a una sola playlist.

La relazione è implementata tramite JPA utilizzando:

- `@OneToMany` nella classe `Playlist`
- `@ManyToOne` nella classe `Video`
- `@JoinColumn` per la chiave esterna che collega il video alla playlist

## API REST

Il progetto implementa operazioni CRUD per la gestione delle playlist e dei video.

Tra le principali operazioni:

- creazione di una playlist
- visualizzazione di tutte le playlist
- ricerca di una playlist tramite ID
- modifica di una playlist
- eliminazione di una playlist
- aggiunta di un video a una playlist
- visualizzazione dei video
- ricerca di un video tramite ID
- modifica di un video

Le API utilizzano DTO separati per le richieste e le risposte, evitando di esporre direttamente le Entity del database.

## Frontend

Il frontend è volutamente semplice ed è stato realizzato con:

- HTML
- CSS (pagina vuota in modo tale che si imposti lo stile a piacimento per sviluppi futuri)
- JavaScript

Viene utilizzato JavaScript per effettuare richieste HTTP alle API REST esposte dal backend Spring Boot.

## Database

Il progetto utilizza **MySQL** come database relazionale.

La struttura multi-tabella permette di approfondire concetti come:

- chiavi primarie
- chiavi esterne
- relazioni tra entità
- mapping ORM con JPA/Hibernate
- operazioni CRUD su entità correlate

## Obiettivo del progetto

L'obiettivo principale del progetto è approfondire lo sviluppo di applicazioni REST con Spring Boot, passando da un'applicazione basata su una singola tabella a una struttura più realistica con entità correlate.

In particolare, il progetto permette di studiare:

- architettura a livelli
- REST API
- Dependency Injection
- Spring Data JPA
- mapping Entity-DTO
- relazioni JPA
- gestione di database relazionali multi-tabella
- comunicazione tra frontend e backend

## Autore

**Salvatore Puglisi**

Progetto realizzato a scopo didattico.
