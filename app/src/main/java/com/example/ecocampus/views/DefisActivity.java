package com.example.ecocampus.views;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;
import com.example.ecocampus.database.DatabaseHelper;
import com.example.ecocampus.models.Defi;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class DefisActivity extends AppCompatActivity {

    private ListView listViewDefis;
    private FloatingActionButton fabAddDefi;
    private DatabaseHelper databaseHelper;
    private int userId;
    private String userRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_defis);

        // Récupération des informations utilisateur
        userId = getIntent().getIntExtra("USER_ID", -1);
        userRole = getIntent().getStringExtra("USER_ROLE");

        databaseHelper = new DatabaseHelper(this);

        listViewDefis = findViewById(R.id.listViewDefis);
        fabAddDefi = findViewById(R.id.fabAddDefi);

        // Gérer la visibilité du FAB selon le rôle
        if ("Etudiant".equals(userRole)) {
            fabAddDefi.setVisibility(View.GONE);
        }

        // Charger les défis
        chargerDefis();

        // Bouton ajouter défi
        fabAddDefi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DefisActivity.this,
                        "Création de défi - À implémenter",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void chargerDefis() {
        List<Defi> defis = databaseHelper.getAllDefis();
        List<String> defiStrings = new ArrayList<>();

        for (Defi defi : defis) {
            defiStrings.add(defi.getNom() + " - " + defi.getPoints() + " points");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                defiStrings);
        listViewDefis.setAdapter(adapter);
    }
}
