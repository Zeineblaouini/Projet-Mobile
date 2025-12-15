package com.example.ecocampus.models;

public class AgentAdministratif extends User {
    private String service;
    private String numeroAgent;

    // Constructeur sans ID (pour insertion)
    public AgentAdministratif(String nom, String prenom, String email, String password,
            String dateNaissance, String ville, String service, String numeroAgent) {
        super(nom, prenom, email, password, dateNaissance, ville, "Agent Administratif");
        this.service = service;
        this.numeroAgent = numeroAgent;
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public AgentAdministratif(int id, String nom, String prenom, String email, String password,
            String dateNaissance, String ville, String service, String numeroAgent) {
        super(id, nom, prenom, email, password, dateNaissance, ville, "Agent Administratif");
        this.service = service;
        this.numeroAgent = numeroAgent;
    }

    // Getters et Setters
    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getNumeroAgent() {
        return numeroAgent;
    }

    public void setNumeroAgent(String numeroAgent) {
        this.numeroAgent = numeroAgent;
    }
}
