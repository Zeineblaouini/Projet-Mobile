package com.example.covoiturationcampus.model;

import com.google.firebase.firestore.IgnoreExtraProperties;

/**
 * Modèle de données pour un trajet de covoiturage.
 * Chaque instance de cette classe représente un document dans la collection "trajets" de Firestore.
 */
@IgnoreExtraProperties // Annotation optionnelle pour ignorer les champs non mappés depuis Firestore
public class Trajet {

    // --- CHAMPS ---

    private String id; // L'ID unique du document dans Firestore, généré automatiquement.
    private String conducteurId; // L'ID unique de l'utilisateur qui conduit.
    private String conducteurPseudo; // Le pseudonyme du conducteur, pour un affichage facile.
    private String destination; // La destination finale du trajet (ex: "Bibliothèque Universitaire").
    private long dateHeureDepart; // La date et l'heure de départ, stockées en timestamp (millisecondes depuis 1970).
    private int placesTotales; // Le nombre total de places disponibles dans le véhicule.
    private int placesReservees; // Le nombre de places actuellement réservées.
    private String statut; // Le statut actuel du trajet ("OUVERT", "COMPLET", "ANNULE").

    // --- CONSTRUCTEUR ---

    /**
     * Constructeur vide requis par Firestore pour désérialiser les documents.
     */
    public Trajet() {}

    // --- GETTERS ET SETTERS ---

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getConducteurId() { return conducteurId; }
    public void setConducteurId(String conducteurId) { this.conducteurId = conducteurId; }

    public String getConducteurPseudo() { return conducteurPseudo; }
    public void setConducteurPseudo(String conducteurPseudo) { this.conducteurPseudo = conducteurPseudo; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public long getDateHeureDepart() { return dateHeureDepart; }
    public void setDateHeureDepart(long dateHeureDepart) { this.dateHeureDepart = dateHeureDepart; }

    public int getPlacesTotales() { return placesTotales; }
    public void setPlacesTotales(int placesTotales) { this.placesTotales = placesTotales; }

    public int getPlacesReservees() { return placesReservees; }
    public void setPlacesReservees(int placesReservees) { this.placesReservees = placesReservees; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = stat; }

    // --- MÉTHODE UTILITAIRE ---

    /**
     * Calcule le nombre de places encore disponibles pour ce trajet.
     * @return Le nombre de places disponibles (placesTotales - placesReservees).
     */
    public int getPlacesDisponibles() {
        return placesTotales - placesReservees;
    }
}