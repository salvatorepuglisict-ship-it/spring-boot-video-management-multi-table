// URL degli endpoint relativi ai Video
const API_VIDEOS = "http://localhost:8080/api/videos";


// ---------------------------------------------------------------------
// GET /api/videos
// Restituisce tutti i Video
// ---------------------------------------------------------------------

async function caricaVideos() {

    // Esegue GET http://localhost:8080/api/videos
    const response = await fetch(API_VIDEOS);

    // Converte il JSON ricevuto dal backend
    // in un array di oggetti JavaScript
    const videos = await response.json();

    const tabella = document.getElementById("video-table");
    // Mostra la tabella solo dopo il click
    tabella.style.display = "table";

    // Recupera la lista HTML
    const lista = document.getElementById("video-list");

    // Svuota la lista per evitare duplicati
    lista.innerHTML = "";

    // Per ogni Video ricevuto
    videos.forEach(video => {

        // Crea una nuova riga della tabella
        const riga = document.createElement("tr");

        // Crea le celle
        const cellaId = document.createElement("td");
        const cellaTitolo = document.createElement("td");
        const cellaDurata = document.createElement("td");
        const cellaLivello = document.createElement("td");

        // Inserisce i dati del Video nelle celle
        cellaId.textContent = video.id;
        cellaTitolo.textContent = video.title;
        cellaDurata.textContent = video.durationMinutes + " minuti";
        cellaLivello.textContent = video.level;

        // Inserisce le celle nella riga
        riga.appendChild(cellaId);
        riga.appendChild(cellaTitolo);
        riga.appendChild(cellaDurata);
        riga.appendChild(cellaLivello);

        // Inserisce la riga nella tabella
        lista.appendChild(riga);
    });
}


// ---------------------------------------------------------------------
// GET /api/videos/{id}
// Restituisce un Video in base all'ID
// ---------------------------------------------------------------------

async function caricaVideoById() {

    // Recupera l'ID inserito dall'utente
    const id = document.getElementById("video-id").value;

    // Esegue GET /api/videos/{id}
    const response = await fetch(API_VIDEOS + "/" + id);

    // Recupera l'elemento HTML dove mostrare il risultato
    const risultato = document.getElementById("video-result");

    if (response.ok) {

        // Converte il JSON ricevuto dal backend
        // in un oggetto JavaScript
        const video = await response.json();

        // Visualizza i dati del Video
        risultato.textContent =
            video.id + " - " +
            video.title + " - " +
            video.durationMinutes + " minuti - " +
            video.level;

    } else {

        risultato.textContent = "Video non trovato";
    }
}


// ---------------------------------------------------------------------
// PUT /api/videos/{id}
// Modifica un Video
// ---------------------------------------------------------------------

async function modificaVideo() {

    // Recupera l'ID del Video da modificare
    const id = document.getElementById("update-video-id").value;

    // Crea un oggetto JavaScript con i nuovi dati
    const video = {

        title: document.getElementById("update-video-title").value,

        durationMinutes: Number(
            document.getElementById("update-video-duration").value
        ),

        level: document.getElementById("update-video-level").value
    };

    // Esegue PUT /api/videos/{id}
    const response = await fetch(API_VIDEOS + "/" + id, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(video)
    });

    // Recupera l'elemento HTML dove mostrare il risultato
    const risultato =
        document.getElementById("update-video-result");

    if (response.ok) {

        // Il backend restituisce il Video modificato
        const videoModificato = await response.json();

        risultato.textContent =
            "Video modificato: " +
            videoModificato.id + " - " +
            videoModificato.title + " - " +
            videoModificato.durationMinutes + " minuti - " +
            videoModificato.level;

        // Aggiorna l'elenco
        caricaVideos();

    } else {

        risultato.textContent =
            "Video non trovato o dati non validi";
    }
}


// ---------------------------------------------------------------------
// DELETE /api/videos/{id}
// Elimina un Video
// ---------------------------------------------------------------------

async function eliminaVideo() {

    // Recupera l'ID del Video da eliminare
    const id = document.getElementById("delete-video-id").value;

    // Esegue DELETE /api/videos/{id}
    const response = await fetch(API_VIDEOS + "/" + id, {

        method: "DELETE"
    });

    // Recupera l'elemento HTML dove mostrare il risultato
    const risultato =
        document.getElementById("delete-video-result");

    if (response.ok) {

        risultato.textContent =
            "Video eliminato con successo";

        // Aggiorna l'elenco
        caricaVideos();

    } else {

        risultato.textContent =
            "Video non trovato";
    }
}