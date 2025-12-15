package com.example.ecocampus.models;

public class Admin extends User {
    // Email et mot de passe hardcodés
    private static final String ADMIN_EMAIL = "admin@ecocampus.com";
    private static final String ADMIN_PASSWORD = "Admin@2025";

    // Constructeur sans ID (pour insertion initiale)
    public Admin() {
        super("Admin", "Système", ADMIN_EMAIL, ADMIN_PASSWORD, "01/01/2000", "Campus", "Admin");
    }

    // Constructeur avec ID (pour lecture depuis BDD)
    public Admin(int id) {
        super(id, "Admin", "Système", ADMIN_EMAIL, ADMIN_PASSWORD, "01/01/2000", "Campus", "Admin");
    }

    // Getters statiques pour les identifiants
    public static String getAdminEmail() {
        return ADMIN_EMAIL;
    }

    public static String getAdminPassword() {
        return ADMIN_PASSWORD;
    }
}
