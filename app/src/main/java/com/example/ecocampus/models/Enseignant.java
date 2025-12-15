package com.example.ecocampus.models;

public class Enseignant extends User {
    private String departement;
    private String grade;

    // Constructeur sans ID (pour insertion)
    public Enseignant(String nom, String prenom, String email, String password,
            String dateNaissance, String ville, String departement, String grade) {
        super(nom, prenom, email, password, dateNaissance, ville, "Enseignant");
        this.departement = departement;
        this.grade = grade;
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Enseignant(int id, String nom, String prenom, String email, String password,
            String dateNaissance, String ville, String departement, String grade) {
        super(id, nom, prenom, email, password, dateNaissance, ville, "Enseignant");
        this.departement = departement;
        this.grade = grade;
    }

    // Getters et Setters
    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
