package com.example.ecocampus.views;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;
import com.example.ecocampus.database.DatabaseHelper;
import com.example.ecocampus.models.Consommation;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ConsommationsActivity extends AppCompatActivity {

    private Spinner spinnerType;
    private EditText etQuantite;
    private Spinner spinnerUnite;
    private EditText etDate;
    private EditText etBatiment;
    private Button btnAjouter;
    private ListView listViewConsommations;

    private DatabaseHelper databaseHelper;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consommations);

        userId = getIntent().getIntExtra("USER_ID", -1);
        databaseHelper = new DatabaseHelper(this);

        // Récupération des composants
        spinnerType = findViewById(R.id.spinnerType);
        etQuantite = findViewById(R.id.etQuantite);
        spinnerUnite = findViewById(R.id.spinnerUnite);
        etDate = findViewById(R.id.etDate);
        etBatiment = findViewById(R.id.etBatiment);
        btnAjouter = findViewById(R.id.btnAjouter);
        listViewConsommations = findViewById(R.id.listViewConsommations);

        // Configuration des spinners
        setupSpinners();

        // DatePicker pour la date
        etDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // Bouton ajouter
        btnAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouterConsommation();
            }
        });

        // Charger l'historique
        chargerConsommations();
    }

    private void setupSpinners() {
        // Types de consommation
        String[] types = { "Électricité", "Eau", "Papier" };
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                types);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(typeAdapter);

        // Unités
        String[] unites = { "kWh", "litres", "kg" };
        ArrayAdapter<String> uniteAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                unites);
        uniteAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUnite.setAdapter(uniteAdapter);
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        String date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                        etDate.setText(date);
                    }
                },
                year, month, day);
        datePickerDialog.show();
    }

    private void ajouterConsommation() {
        String type = spinnerType.getSelectedItem().toString();
        String quantiteStr = etQuantite.getText().toString().trim();
        String unite = spinnerUnite.getSelectedItem().toString();
        String date = etDate.getText().toString().trim();
        String batiment = etBatiment.getText().toString().trim();

        if (quantiteStr.isEmpty() || date.isEmpty() || batiment.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        double quantite = Double.parseDouble(quantiteStr);

        Consommation consommation = new Consommation(type, quantite, unite, date, batiment, userId);
        long result = databaseHelper.addConsommation(consommation);

        if (result != -1) {
            Toast.makeText(this, "Consommation ajoutée avec succès", Toast.LENGTH_SHORT).show();
            // Réinitialiser les champs
            etQuantite.setText("");
            etDate.setText("");
            etBatiment.setText("");
            // Recharger la liste
            chargerConsommations();
        } else {
            Toast.makeText(this, "Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
        }
    }

    private void chargerConsommations() {
        List<Consommation> consommations = databaseHelper.getAllConsommations();
        List<String> consoStrings = new ArrayList<>();

        for (Consommation conso : consommations) {
            consoStrings.add(conso.getType() + ": " + conso.getQuantite() + " " +
                    conso.getUnite() + " - " + conso.getBatiment() + " (" + conso.getDate() + ")");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                consoStrings);
        listViewConsommations.setAdapter(adapter);
    }
}
