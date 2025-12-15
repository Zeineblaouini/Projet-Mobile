package com.example.ecocampus.views;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;

public class AdminDashboardActivity extends AppCompatActivity {

    private Button btnGererUtilisateurs;
    private Button btnGererDefis;
    private Button btnGererEvenements;
    private Button btnVoirCovoiturages;
    private Button btnVoirConsommations;
    private Button btnStatistiques;
    private Button btnDeconnexion;

    private int userId;
    private String userNom;
    private String userPrenom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Récupération des informations utilisateur
        Intent intent = getIntent();
        userId = intent.getIntExtra("USER_ID", -1);
        userNom = intent.getStringExtra("USER_NOM");
        userPrenom = intent.getStringExtra("USER_PRENOM");

        Toast.makeText(this, "Bienvenue Administrateur " + userPrenom, Toast.LENGTH_SHORT).show();

        // Récupération des boutons
        btnGererUtilisateurs = findViewById(R.id.btnGererUtilisateurs);
        btnGererDefis = findViewById(R.id.btnGererDefis);
        btnGererEvenements = findViewById(R.id.btnGererEvenements);
        btnVoirCovoiturages = findViewById(R.id.btnVoirCovoiturages);
        btnVoirConsommations = findViewById(R.id.btnVoirConsommations);
        btnStatistiques = findViewById(R.id.btnStatistiques);
        btnDeconnexion = findViewById(R.id.btnDeconnexion);

        // Gérer Utilisateurs
        btnGererUtilisateurs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Gestion des utilisateurs - En développement",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Gérer Défis
        btnGererDefis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Gestion des défis - En développement",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Gérer Événements
        btnGererEvenements.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Gestion des événements - En développement",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Voir Covoiturages
        btnVoirCovoiturages.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Visualisation des covoiturages - En développement",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Voir Consommations
        btnVoirConsommations.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Visualisation des consommations - En développement",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Statistiques Globales
        btnStatistiques.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Statistiques globales - En développement",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Déconnexion
        btnDeconnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this,
                        "Déconnexion...",
                        Toast.LENGTH_SHORT).show();

                // Retour à l'écran de connexion
                Intent intent = new Intent(AdminDashboardActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public void onBackPressed() {
        Toast.makeText(this,
                "Utilisez le bouton de déconnexion pour quitter",
                Toast.LENGTH_SHORT).show();
    }
}
