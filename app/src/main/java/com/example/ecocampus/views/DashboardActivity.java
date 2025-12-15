package com.example.ecocampus.views;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;

public class DashboardActivity extends AppCompatActivity {

    // Déclaration des boutons
    private Button button1; // Gérer les Défis
    private Button button2; // Trouver covoiturage
    private Button button3; // Gérer les événements
    private Button button4; // Gérer Consommations

    // Informations de l'utilisateur connecté
    private int userId;
    private String userNom;
    private String userPrenom;
    private String userRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Récupération des informations utilisateur depuis l'Intent
        Intent intent = getIntent();
        userId = intent.getIntExtra("USER_ID", -1);
        userNom = intent.getStringExtra("USER_NOM");
        userPrenom = intent.getStringExtra("USER_PRENOM");
        userRole = intent.getStringExtra("USER_ROLE");

        // Afficher un message de bienvenue
        if (userId != -1) {
            Toast.makeText(this,
                    "Bienvenue " + userPrenom + " " + userNom + " (" + userRole + ")",
                    Toast.LENGTH_SHORT).show();
        }

        // Récupération des boutons
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);

        // Gérer la visibilité des boutons selon le rôle
        setupButtonsVisibility();

        // Bouton 1 : Gérer les Défis
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, DefisActivity.class);
                intent.putExtra("USER_ID", userId);
                intent.putExtra("USER_ROLE", userRole);
                startActivity(intent);
            }
        });

        // Bouton 2 : Trouver covoiturage
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, CovoiturageActivity.class);
                intent.putExtra("USER_ID", userId);
                intent.putExtra("USER_ROLE", userRole);
                startActivity(intent);
            }
        });

        // Bouton 3 : Gérer les événements
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, EvenementsActivity.class);
                intent.putExtra("USER_ID", userId);
                intent.putExtra("USER_ROLE", userRole);
                startActivity(intent);
            }
        });

        // Bouton 4 : Gérer Consommations
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, ConsommationsActivity.class);
                intent.putExtra("USER_ID", userId);
                startActivity(intent);
            }
        });
    }

    /**
     * Gérer la visibilité des boutons selon le rôle
     */
    private void setupButtonsVisibility() {
        if (userRole == null) {
            return;
        }

        switch (userRole) {
            case "Etudiant":
                // Étudiant : Défis, Covoiturage, Événements
                button1.setVisibility(View.VISIBLE);
                button2.setVisibility(View.VISIBLE);
                button3.setVisibility(View.VISIBLE);
                button4.setVisibility(View.GONE);
                break;

            case "Enseignant":
                // Enseignant : Défis, Événements (pas de Covoiturage ni Consommations)
                button1.setVisibility(View.VISIBLE);
                button2.setVisibility(View.GONE);
                button3.setVisibility(View.VISIBLE);
                button4.setVisibility(View.GONE);
                break;

            case "Agent Administratif":
                // Agent : Consommations uniquement
                button1.setVisibility(View.GONE);
                button2.setVisibility(View.GONE);
                button3.setVisibility(View.GONE);
                button4.setVisibility(View.VISIBLE);
                break;

            default:
                // Par défaut, tout masquer
                button1.setVisibility(View.GONE);
                button2.setVisibility(View.GONE);
                button3.setVisibility(View.GONE);
                button4.setVisibility(View.GONE);
                break;
        }
    }

    /**
     * Gestion du bouton retour
     * Empêcher le retour à l'écran de connexion
     */
    @Override
    public void onBackPressed() {
        Toast.makeText(this,
                "Utilisez le bouton de déconnexion pour quitter",
                Toast.LENGTH_SHORT).show();
    }
}