package com.example.ecocampus.models;

public class Etudiant extends User {
    private int scoreEco;
    private String niveau;
    private String specialite;

    // Constructeur sans ID (pour insertion)
    public Etudiant(String nom, String prenom, String email, String password,
            String dateNaissance, String ville, String niveau, String specialite) {
        super(nom, prenom, email, password, dateNaissance, ville, "Etudiant");
        this.scoreEco = 0; // Score initial à 0
        this.niveau = niveau;
        this.specialite = specialite;
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Etudiant(int id, String nom, String prenom, String email, String password,
            String dateNaissance, String ville, int scoreEco, String niveau, String specialite) {
        super(id, nom, prenom, email, password, dateNaissance, ville, "Etudiant");
        this.scoreEco = scoreEco;
        this.niveau = niveau;
        this.specialite = specialite;
    }

    // Méthode pour ajouter des points
    public void ajouterPoints(int points) {
        this.scoreEco += points;
    }

    // Getters et Setters
    public int getScoreEco() {
        return scoreEco;
    }

    public void setScoreEco(int scoreEco) {
        this.scoreEco = scoreEco;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
}
