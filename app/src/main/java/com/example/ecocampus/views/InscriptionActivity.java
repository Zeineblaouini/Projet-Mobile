package com.example.ecocampus.views;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;
import com.example.ecocampus.database.DatabaseHelper;
import com.example.ecocampus.models.*;

import java.util.Calendar;

public class InscriptionActivity extends AppCompatActivity {

    // Déclaration des composants communs
    private EditText etNom;
    private EditText etPrenom;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etDate;
    private EditText etVille;
    private Button btnRetourInscription;

    // Spinner pour le rôle
    private Spinner spinnerRole;

    // Layouts conditionnels
    private LinearLayout layoutEtudiant;
    private LinearLayout layoutEnseignant;
    private LinearLayout layoutAgent;

    // Champs spécifiques Étudiant
    private EditText etNiveau;
    private EditText etSpecialite;

    // Champs spécifiques Enseignant
    private EditText etDepartement;
    private EditText etGrade;

    // Champs spécifiques Agent
    private EditText etService;
    private EditText etNumeroAgent;

    // Base de données
    private DatabaseHelper databaseHelper;

    // Rôle sélectionné
    private String roleSelectionne = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inscription);

        // Initialisation de la base de données
        databaseHelper = new DatabaseHelper(this);

        // Récupération des composants communs
        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etDate = findViewById(R.id.etDate);
        etVille = findViewById(R.id.etVille);
        btnRetourInscription = findViewById(R.id.btnRetourInscription);

        // Récupération du Spinner et des layouts conditionnels
        spinnerRole = findViewById(R.id.spinnerRole);
        layoutEtudiant = findViewById(R.id.layoutEtudiant);
        layoutEnseignant = findViewById(R.id.layoutEnseignant);
        layoutAgent = findViewById(R.id.layoutAgent);

        // Récupération des champs spécifiques
        etNiveau = findViewById(R.id.etNiveau);
        etSpecialite = findViewById(R.id.etSpecialite);
        etDepartement = findViewById(R.id.etDepartement);
        etGrade = findViewById(R.id.etGrade);
        etService = findViewById(R.id.etService);
        etNumeroAgent = findViewById(R.id.etNumeroAgent);

        // Configuration du Spinner de rôle
        setupRoleSpinner();

        // Sélecteur de date
        etDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // Bouton S'inscrire
        btnRetourInscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inscription();
            }
        });
    }

    /**
     * Configuration du Spinner de rôle
     */
    private void setupRoleSpinner() {
        // Créer la liste des rôles (sans Admin)
        String[] roles = { "Sélectionner un rôle", "Etudiant", "Enseignant", "Agent Administratif" };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                roles);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRole.setAdapter(adapter);

        // Listener pour afficher/masquer les champs selon le rôle
        spinnerRole.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Masquer tous les layouts
                layoutEtudiant.setVisibility(View.GONE);
                layoutEnseignant.setVisibility(View.GONE);
                layoutAgent.setVisibility(View.GONE);

                // Afficher le layout correspondant
                roleSelectionne = roles[position];
                switch (roleSelectionne) {
                    case "Etudiant":
                        layoutEtudiant.setVisibility(View.VISIBLE);
                        break;
                    case "Enseignant":
                        layoutEnseignant.setVisibility(View.VISIBLE);
                        break;
                    case "Agent Administratif":
                        layoutAgent.setVisibility(View.VISIBLE);
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                roleSelectionne = "";
            }
        });
    }

    /**
     * Affiche un DatePicker pour sélectionner la date de naissance
     */
    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                InscriptionActivity.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        String date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                        etDate.setText(date);
                    }
                },
                year, month, day);

        // Limiter la date à 18 ans minimum
        calendar.add(Calendar.YEAR, -18);
        datePickerDialog.getDatePicker().setMaxDate(calendar.getTimeInMillis());

        datePickerDialog.show();
    }

    /**
     * Méthode pour gérer l'inscription
     */
    private void inscription() {
        // Récupération des valeurs communes
        String nom = etNom.getText().toString().trim();
        String prenom = etPrenom.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String dateNaissance = etDate.getText().toString().trim();
        String ville = etVille.getText().toString().trim();

        // Validation des champs communs
        if (nom.isEmpty()) {
            etNom.setError("Le nom est requis");
            etNom.requestFocus();
            return;
        }

        if (prenom.isEmpty()) {
            etPrenom.setError("Le prénom est requis");
            etPrenom.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("L'email est requis");
            etEmail.requestFocus();
            return;
        }

        if (!isValidEmail(email)) {
            etEmail.setError("Format d'email invalide");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Le mot de passe est requis");
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Le mot de passe doit contenir au moins 6 caractères");
            etPassword.requestFocus();
            return;
        }

        if (dateNaissance.isEmpty()) {
            etDate.setError("La date de naissance est requise");
            etDate.requestFocus();
            return;
        }

        if (ville.isEmpty()) {
            etVille.setError("La ville est requise");
            etVille.requestFocus();
            return;
        }

        // Validation du rôle
        if (roleSelectionne.isEmpty() || roleSelectionne.equals("Sélectionner un rôle")) {
            Toast.makeText(this, "Veuillez sélectionner un rôle", Toast.LENGTH_SHORT).show();
            return;
        }

        // Vérifier si l'email existe déjà
        if (databaseHelper.emailExists(email)) {
            etEmail.setError("Cet email est déjà utilisé");
            etEmail.requestFocus();
            Toast.makeText(this, "Un compte existe déjà avec cet email", Toast.LENGTH_SHORT).show();
            return;
        }

        // Créer l'utilisateur selon le rôle sélectionné
        User newUser = null;

        switch (roleSelectionne) {
            case "Etudiant":
                String niveau = etNiveau.getText().toString().trim();
                String specialite = etSpecialite.getText().toString().trim();

                if (niveau.isEmpty()) {
                    etNiveau.setError("Le niveau est requis");
                    etNiveau.requestFocus();
                    return;
                }

                if (specialite.isEmpty()) {
                    etSpecialite.setError("La spécialité est requise");
                    etSpecialite.requestFocus();
                    return;
                }

                newUser = new Etudiant(nom, prenom, email, password, dateNaissance, ville, niveau, specialite);
                break;

            case "Enseignant":
                String departement = etDepartement.getText().toString().trim();
                String grade = etGrade.getText().toString().trim();

                if (departement.isEmpty()) {
                    etDepartement.setError("Le département est requis");
                    etDepartement.requestFocus();
                    return;
                }

                if (grade.isEmpty()) {
                    etGrade.setError("Le grade est requis");
                    etGrade.requestFocus();
                    return;
                }

                newUser = new Enseignant(nom, prenom, email, password, dateNaissance, ville, departement, grade);
                break;

            case "Agent Administratif":
                String service = etService.getText().toString().trim();
                String numeroAgent = etNumeroAgent.getText().toString().trim();

                if (service.isEmpty()) {
                    etService.setError("Le service est requis");
                    etService.requestFocus();
                    return;
                }

                if (numeroAgent.isEmpty()) {
                    etNumeroAgent.setError("Le numéro d'agent est requis");
                    etNumeroAgent.requestFocus();
                    return;
                }

                newUser = new AgentAdministratif(nom, prenom, email, password, dateNaissance, ville, service,
                        numeroAgent);
                break;
        }

        // Ajouter à la base de données
        if (newUser != null) {
            long result = databaseHelper.addUser(newUser);

            if (result != -1) {
                // Inscription réussie
                Toast.makeText(this,
                        "Inscription réussie ! Bienvenue " + prenom + " !",
                        Toast.LENGTH_LONG).show();

                // Retour à la page de connexion
                finish();
            } else {
                // Erreur lors de l'inscription
                Toast.makeText(this,
                        "Erreur lors de l'inscription. Veuillez réessayer.",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

    /**
     * Validation du format email
     */
    private boolean isValidEmail(String email) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
}