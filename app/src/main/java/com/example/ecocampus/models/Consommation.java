package com.example.ecocampus.models;

public class Consommation {
    private int id;
    private String type;
    private double quantite;
    private String unite;
    private String date;
    private String batiment;
    private int idAgent;

    // Constructeur sans ID (pour insertion)
    public Consommation(String type, double quantite, String unite, String date,
            String batiment, int idAgent) {
        this.type = type;
        this.quantite = quantite;
        this.unite = unite;
        this.date = date;
        this.batiment = batiment;
        this.idAgent = idAgent;
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Consommation(int id, String type, double quantite, String unite, String date,
            String batiment, int idAgent) {
        this.id = id;
        this.type = type;
        this.quantite = quantite;
        this.unite = unite;
        this.date = date;
        this.batiment = batiment;
        this.idAgent = idAgent;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getBatiment() {
        return batiment;
    }

    public void setBatiment(String batiment) {
        this.batiment = batiment;
    }

    public int getIdAgent() {
        return idAgent;
    }

    public void setIdAgent(int idAgent) {
        this.idAgent = idAgent;
    }
}
