package com.example.ecocampus.views;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ecocampus.R;
import com.example.ecocampus.database.DatabaseHelper;
import com.example.ecocampus.models.User;
import com.example.ecocampus.models.Admin;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants
    private EditText editTextUsername;
    private EditText editTextPassword;
    private TextView txtFormVal;
    private TextView txtUsername;
    private TextView txtPwd;
    private Button btnConnect;
    private Button btnInscrire;

    // Base de données
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation de la base de données
        databaseHelper = new DatabaseHelper(this);

        // Récupération des composants du layout
        editTextUsername = findViewById(R.id.editTextusername);
        editTextPassword = findViewById(R.id.editTextPassword);
        txtFormVal = findViewById(R.id.txtformval);
        txtUsername = findViewById(R.id.txtusername);
        txtPwd = findViewById(R.id.txtpwd);
        btnConnect = findViewById(R.id.btnconnect1);
        btnInscrire = findViewById(R.id.btnInscrire);

        // Bouton Se Connecter
        btnConnect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                connexion();
            }
        });

        // Bouton S'inscrire (redirection vers InscriptionActivity)
        btnInscrire.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, InscriptionActivity.class);
                startActivity(intent);
            }
        });
    }

    /**
     * Méthode pour gérer la connexion
     */
    private void connexion() {
        // Réinitialiser les messages d'erreur
        txtFormVal.setText("");
        txtUsername.setText("");
        txtPwd.setText("");

        // Récupération des valeurs saisies
        String username = editTextUsername.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        // Validation des champs
        boolean isValid = true;

        if (username.isEmpty()) {
            txtUsername.setText("⚠ Le nom d'utilisateur est requis");
            isValid = false;
        }

        if (password.isEmpty()) {
            txtPwd.setText("⚠ Le mot de passe est requis");
            isValid = false;
        }

        if (!isValid) {
            txtFormVal.setText("⚠ Veuillez remplir tous les champs");
            return;
        }

        // Vérification dans la base de données
        User user = databaseHelper.getUser(username, password);

        if (user != null) {
            // Connexion réussie
            Toast.makeText(MainActivity.this,
                    "Bienvenue " + user.getPrenom() + " " + user.getNom() + " !",
                    Toast.LENGTH_LONG).show();

            // Vérifier le type d'utilisateur pour redirection
            if (user instanceof Admin) {
                // Redirection vers AdminDashboard
                Intent intent = new Intent(MainActivity.this, AdminDashboardActivity.class);
                intent.putExtra("USER_ID", user.getId());
                intent.putExtra("USER_NOM", user.getNom());
                intent.putExtra("USER_PRENOM", user.getPrenom());
                intent.putExtra("USER_ROLE", user.getRole());
                startActivity(intent);
            } else {
                // Redirection vers Dashboard normal
                Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                intent.putExtra("USER_ID", user.getId());
                intent.putExtra("USER_NOM", user.getNom());
                intent.putExtra("USER_PRENOM", user.getPrenom());
                intent.putExtra("USER_ROLE", user.getRole());
                startActivity(intent);
            }

            // Fermer l'activité de connexion
            finish();
        } else {
            // Échec de connexion
            txtFormVal.setText("⚠ Email ou mot de passe incorrect");
            Toast.makeText(MainActivity.this,
                    "Identifiants incorrects",
                    Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Méthode appelée lors de la reprise de l'activité
     * Réinitialise les champs
     */
    @Override
    protected void onResume() {
        super.onResume();
        // Réinitialiser les champs lors du retour
        editTextUsername.setText("");
        editTextPassword.setText("");
        txtFormVal.setText("");
        txtUsername.setText("");
        txtPwd.setText("");
    }
}