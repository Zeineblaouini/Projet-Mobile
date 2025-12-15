package com.example.ecocampus.views;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;
import com.example.ecocampus.database.DatabaseHelper;
import com.example.ecocampus.models.Covoiturage;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class CovoiturageActivity extends AppCompatActivity {

    private ListView listViewCovoiturages;
    private FloatingActionButton fabAddCovoiturage;
    private DatabaseHelper databaseHelper;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_covoiturage);

        userId = getIntent().getIntExtra("USER_ID", -1);
        databaseHelper = new DatabaseHelper(this);

        listViewCovoiturages = findViewById(R.id.listViewCovoiturages);
        fabAddCovoiturage = findViewById(R.id.fabAddCovoiturage);

        // Charger les covoiturages
        chargerCovoiturages();

        // Bouton ajouter covoiturage
        fabAddCovoiturage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(CovoiturageActivity.this,
                        "Proposition de trajet - À implémenter",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void chargerCovoiturages() {
        List<Covoiturage> covoiturages = databaseHelper.getAllCovoiturages();
        List<String> covStrings = new ArrayList<>();

        for (Covoiturage cov : covoiturages) {
            covStrings.add(cov.getDepart() + " → " + cov.getDestination() +
                    " (" + cov.getPlacesDisponibles() + " places)");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                covStrings);
        listViewCovoiturages.setAdapter(adapter);
    }
}
