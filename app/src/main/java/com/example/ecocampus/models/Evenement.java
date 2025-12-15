package com.example.ecocampus.models;

public class Evenement {
    private int id;
    private String titre;
    private String description;
    private String date;
    private String heure;
    private String lieu;
    private int capaciteMax;
    private int idOrganisateur;
    private String participants; // IDs séparés par virgules

    // Constructeur sans ID (pour insertion)
    public Evenement(String titre, String description, String date, String heure,
            String lieu, int capaciteMax, int idOrganisateur) {
        this.titre = titre;
        this.description = description;
        this.date = date;
        this.heure = heure;
        this.lieu = lieu;
        this.capaciteMax = capaciteMax;
        this.idOrganisateur = idOrganisateur;
        this.participants = ""; // Vide au départ
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Evenement(int id, String titre, String description, String date, String heure,
            String lieu, int capaciteMax, int idOrganisateur, String participants) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.date = date;
        this.heure = heure;
        this.lieu = lieu;
        this.capaciteMax = capaciteMax;
        this.idOrganisateur = idOrganisateur;
        this.participants = participants;
    }

    // Méthode pour ajouter un participant
    public boolean ajouterParticipant(int idUser) {
        // Compter le nombre actuel de participants
        int nbParticipants = participants.isEmpty() ? 0 : participants.split(",").length;

        if (nbParticipants < capaciteMax) {
            if (participants.isEmpty()) {
                participants = String.valueOf(idUser);
            } else {
                participants += "," + idUser;
            }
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

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public int getCapaciteMax() {
        return capaciteMax;
    }

    public void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }

    public int getIdOrganisateur() {
        return idOrganisateur;
    }

    public void setIdOrganisateur(int idOrganisateur) {
        this.idOrganisateur = idOrganisateur;
    }

    public String getParticipants() {
        return participants;
    }

    public void setParticipants(String participants) {
        this.participants = participants;
    }
}
