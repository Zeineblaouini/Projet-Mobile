package com.example.ecocampus;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.Calendar;

public class MainActivity2 extends AppCompatActivity {

    EditText etNom, etPrenom, etEmail, etPassword, etDate;
    Button btnInscrire;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inscription);

        // Récupération des champs
        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etDate = findViewById(R.id.etDate);
        btnInscrire = findViewById(R.id.btnRetourInscription);

        // ===============================
        //        DATE PICKER
        // ===============================
        etDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(
                    MainActivity2.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        etDate.setText(date);
                    },
                    year, month, day
            );

            dialog.show();
        });

        // ===============================
        //     VALIDATION DES CHAMPS
        // ===============================
        btnInscrire.setOnClickListener(v -> {
            if (etNom.getText().toString().isEmpty()) {
                etNom.setError("Veuillez saisir votre nom");
                return;
            }
            if (etPrenom.getText().toString().isEmpty()) {
                etPrenom.setError("Veuillez saisir votre prénom");
                return;
            }
            if (etEmail.getText().toString().isEmpty()) {
                etEmail.setError("Veuillez saisir votre email");
                return;


            }
            if (etPassword.getText().toString().isEmpty()) {
                etPassword.setError("Veuillez saisir un mot de passe");
                return;
            }
            if (etDate.getText().toString().isEmpty()) {
                etDate.setError("Veuillez choisir une date");
                return;
            }

            Toast.makeText(MainActivity2.this, "Inscription réussie !", Toast.LENGTH_LONG).show();
        });
    }
}
