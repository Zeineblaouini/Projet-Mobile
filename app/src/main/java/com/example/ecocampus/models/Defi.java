package com.example.ecocampus.models;

public class Defi {
    private int id;
    private String nom;
    private String description;
    private int points;
    private String dateDebut;
    private String dateFin;
    private int idCreateur;
    private String statut;

    // Constructeur sans ID (pour insertion)
    public Defi(String nom, String description, int points, String dateDebut,
            String dateFin, int idCreateur) {
        this.nom = nom;
        this.description = description;
        this.points = points;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.idCreateur = idCreateur;
        this.statut = "Actif"; // Statut par défaut
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Defi(int id, String nom, String description, int points, String dateDebut,
            String dateFin, int idCreateur, String statut) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.points = points;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.idCreateur = idCreateur;
        this.statut = statut;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }

    public int getIdCreateur() {
        return idCreateur;
    }

    public void setIdCreateur(int idCreateur) {
        this.idCreateur = idCreateur;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
