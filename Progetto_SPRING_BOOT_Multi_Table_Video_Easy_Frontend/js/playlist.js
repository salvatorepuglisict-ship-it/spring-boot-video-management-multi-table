// URL degli endpoint relativi alle Playlist
const API_PLAYLISTS = "http://localhost:8080/api/playlists";


// ---------------------------------------------------------------------
// GET /api/playlists
// Restituisce tutte le Playlist
// ---------------------------------------------------------------------

async function caricaPlaylists() {

    const response = await fetch(API_PLAYLISTS);

    const playlists = await response.json();

    const tabella = document.getElementById("playlist-table");
    // Mostra la tabella solo dopo il click
    tabella.style.display = "table";

    // Adesso playlist-list è il <tbody> della tabella
    const lista = document.getElementById("playlist-list");

    // Svuota le vecchie righe
    lista.innerHTML = "";

    playlists.forEach(playlist => {

        // Crea una riga della tabella
        const riga = document.createElement("tr");

        // Crea le quattro celle
        const cellaId = document.createElement("td");
        const cellaTitolo = document.createElement("td");
        const cellaAutore = document.createElement("td");
        const cellaCategoria = document.createElement("td");

        // Inserisce i dati nelle celle
        cellaId.textContent = playlist.id;
        cellaTitolo.textContent = playlist.title;
        cellaAutore.textContent = playlist.author;
        cellaCategoria.textContent = playlist.category;

        // Inserisce le celle nella riga
        riga.appendChild(cellaId);
        riga.appendChild(cellaTitolo);
        riga.appendChild(cellaAutore);
        riga.appendChild(cellaCategoria);

        // Inserisce la riga nella tabella
        lista.appendChild(riga);
    });
}


// ---------------------------------------------------------------------
// GET /api/playlists/{id}
// Restituisce una Playlist in base all'ID
// ---------------------------------------------------------------------

async function caricaPlaylistById() {

    // Recupera l'ID inserito dall'utente
    const id = document.getElementById("playlist-id").value;

    // Esegue GET /api/playlists/{id}
    const response = await fetch(API_PLAYLISTS + "/" + id);

    // Recupera l'elemento HTML dove mostrare il risultato
    const risultato = document.getElementById("playlist-result");

    if (response.ok) {

        // Converte il JSON in un oggetto JavaScript
        const playlist = await response.json();

        risultato.textContent =
            playlist.id + " - " +
            playlist.title + " - " +
            playlist.author + " - " +
            playlist.category;

    } else {

        risultato.textContent = "Playlist non trovata";
    }
}


// ---------------------------------------------------------------------
// POST /api/playlists
// Crea una nuova Playlist
// ---------------------------------------------------------------------

async function creaPlaylist() {

    // Crea un oggetto JavaScript con i dati inseriti dall'utente
    const playlist = {

        title: document.getElementById("title").value,

        author: document.getElementById("author").value,

        category: document.getElementById("category").value
    };

    // Invia la Playlist al backend
    const response = await fetch(API_PLAYLISTS, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        // Converte l'oggetto JavaScript in JSON
        body: JSON.stringify(playlist)
    });

    if (response.ok) {

        alert("Playlist creata!");

        // Aggiorna l'elenco delle Playlist
        caricaPlaylists();

    } else {

        alert("Errore nella creazione");
    }
}


// ---------------------------------------------------------------------
// PUT /api/playlists/{id}
// Modifica una Playlist
// ---------------------------------------------------------------------

async function modificaPlaylist() {

    // Recupera l'ID della Playlist da modificare
    const id = document.getElementById("update-id").value;

    // Crea un oggetto con i nuovi dati
    const playlist = {

        title: document.getElementById("update-title").value,

        author: document.getElementById("update-author").value,

        category: document.getElementById("update-category").value
    };

    // Esegue PUT /api/playlists/{id}
    const response = await fetch(API_PLAYLISTS + "/" + id, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(playlist)
    });

    // Recupera l'elemento HTML dove mostrare il risultato
    const risultato = document.getElementById("update-result");

    if (response.ok) {

        // Il backend restituisce la Playlist modificata
        const playlistModificata = await response.json();

        risultato.textContent =
            "Playlist modificata: " +
            playlistModificata.id + " - " +
            playlistModificata.title + " - " +
            playlistModificata.author + " - " +
            playlistModificata.category;

        // Aggiorna l'elenco
        caricaPlaylists();

    } else {

        risultato.textContent =
            "Playlist non trovata o dati non validi";
    }
}


// ---------------------------------------------------------------------
// DELETE /api/playlists/{id}
// Elimina una Playlist
// ---------------------------------------------------------------------

async function eliminaPlaylist() {

    // Recupera l'ID della Playlist da eliminare
    const id = document.getElementById("delete-id").value;

    // Esegue DELETE /api/playlists/{id}
    const response = await fetch(API_PLAYLISTS + "/" + id, {

        method: "DELETE"
    });

    // Recupera l'elemento HTML dove mostrare il risultato
    const risultato = document.getElementById("delete-result");

    if (response.ok) {

        risultato.textContent =
            "Playlist eliminata con successo";

        // Aggiorna l'elenco
        caricaPlaylists();

    } else {

        risultato.textContent =
            "Playlist non trovata";
    }
}


// ---------------------------------------------------------------------
// GET /api/playlists/{id}/videos
// Restituisce tutti i Video appartenenti a una Playlist
// ---------------------------------------------------------------------

async function caricaVideoPlaylist() {

    // Recupera l'ID della Playlist
    const id =
        document.getElementById("playlist-video-id").value;

    // Esegue GET /api/playlists/{id}/videos
    const response = await fetch(
        API_PLAYLISTS + "/" + id + "/videos"
    );

    // Recupera la lista HTML
    const lista =
        document.getElementById("playlist-video-list");

    // Svuota eventuali risultati precedenti
    lista.innerHTML = "";

    if (response.ok) {

        // Il backend restituisce una lista di VideoResponse
        const videos = await response.json();

        // Visualizza ogni Video
        videos.forEach(video => {

            const elemento =
                document.createElement("li");

            elemento.textContent =
                video.id + " - " +
                video.title + " - " +
                video.durationMinutes + " minuti - " +
                video.level;

            lista.appendChild(elemento);
        });

    } else {

        const elemento =
            document.createElement("li");

        elemento.textContent =
            "Playlist non trovata";

        lista.appendChild(elemento);
    }
}

async function aggiungiVideo() {

    const playlistId =
        document.getElementById("new-video-playlist-id").value;

    const video = {
        title: document.getElementById("new-video-title").value,
        durationMinutes: Number(
            document.getElementById("new-video-duration").value
        ),
        level: document.getElementById("new-video-level").value
    };

    const response = await fetch(
        API_PLAYLISTS + "/" + playlistId + "/videos",
        {
            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(video)
        }
    );

    const risultato =
        document.getElementById("new-video-result");

    if (response.ok) {
        risultato.textContent =
            "Video inserito correttamente";
    } else {
        risultato.textContent =
            "Errore: Playlist non trovata o dati non validi";
    }
}