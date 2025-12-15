package com.example.ecocampus.views;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;
import com.example.ecocampus.database.DatabaseHelper;
import com.example.ecocampus.models.Evenement;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class EvenementsActivity extends AppCompatActivity {

    private ListView listViewEvenements;
    private FloatingActionButton fabAddEvenement;
    private DatabaseHelper databaseHelper;
    private int userId;
    private String userRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evenements);

        userId = getIntent().getIntExtra("USER_ID", -1);
        userRole = getIntent().getStringExtra("USER_ROLE");
        databaseHelper = new DatabaseHelper(this);

        listViewEvenements = findViewById(R.id.listViewEvenements);
        fabAddEvenement = findViewById(R.id.fabAddEvenement);

        // Gérer la visibilité du FAB selon le rôle
        if ("Etudiant".equals(userRole)) {
            fabAddEvenement.setVisibility(View.GONE);
        }

        // Charger les événements
        chargerEvenements();

        // Bouton ajouter événement
        fabAddEvenement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(EvenementsActivity.this,
                        "Création d'événement - À implémenter",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void chargerEvenements() {
        List<Evenement> evenements = databaseHelper.getAllEvenements();
        List<String> evtStrings = new ArrayList<>();

        for (Evenement evt : evenements) {
            evtStrings.add(evt.getTitre() + " - " + evt.getDate() + " à " + evt.getLieu());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                evtStrings);
        listViewEvenements.setAdapter(adapter);
    }
}
