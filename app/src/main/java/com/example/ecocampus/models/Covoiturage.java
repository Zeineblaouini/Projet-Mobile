package com.example.ecocampus.models;

public class Covoiturage {
    private int id;
    private int idConducteur;
    private String nomConducteur;
    private String depart;
    private String destination;
    private String date;
    private String heure;
    private int placesDisponibles;
    private int placesTotal;
    private String participants; // IDs séparés par virgules

    // Constructeur sans ID (pour insertion)
    public Covoiturage(int idConducteur, String nomConducteur, String depart, String destination,
            String date, String heure, int placesTotal) {
        this.idConducteur = idConducteur;
        this.nomConducteur = nomConducteur;
        this.depart = depart;
        this.destination = destination;
        this.date = date;
        this.heure = heure;
        this.placesTotal = placesTotal;
        this.placesDisponibles = placesTotal;
        this.participants = ""; // Vide au départ
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Covoiturage(int id, int idConducteur, String nomConducteur, String depart,
            String destination, String date, String heure, int placesDisponibles,
            int placesTotal, String participants) {
        this.id = id;
        this.idConducteur = idConducteur;
        this.nomConducteur = nomConducteur;
        this.depart = depart;
        this.destination = destination;
        this.date = date;
        this.heure = heure;
        this.placesDisponibles = placesDisponibles;
        this.placesTotal = placesTotal;
        this.participants = participants;
    }

    // Méthode pour ajouter un participant
    public boolean ajouterParticipant(int idEtudiant) {
        if (placesDisponibles > 0) {
            if (participants.isEmpty()) {
                participants = String.valueOf(idEtudiant);
            } else {
                participants += "," + idEtudiant;
            }
            placesDisponibles--;
            return true;
        }
        return false;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdConducteur() {
        return idConducteur;
    }

    public void setIdConducteur(int idConducteur) {
        this.idConducteur = idConducteur;
    }

    public String getNomConducteur() {
        return nomConducteur;
    }

    public void setNomConducteur(String nomConducteur) {
        this.nomConducteur = nomConducteur;
    }

    public String getDepart() {
        return depart;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public int getPlacesDisponibles() {
        return placesDisponibles;
    }

    public void setPlacesDisponibles(int placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }

    public int getPlacesTotal() {
        return placesTotal;
    }

    public void setPlacesTotal(int placesTotal) {
        this.placesTotal = placesTotal;
    }

    public String getParticipants() {
        return participants;
    }

    public void setParticipants(String participants) {
        this.participants = participants;
    }
}
