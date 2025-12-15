package com.example.ecocampus.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.ecocampus.models.*;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Nom et version de la base de données
    private static final String DATABASE_NAME = "EcoCampus.db";
    private static final int DATABASE_VERSION = 2; // Incrémenté pour migration

    // Table Users (polymorphe)
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOM = "nom";
    private static final String COLUMN_PRENOM = "prenom";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_DATE_NAISSANCE = "dateNaissance";
    private static final String COLUMN_VILLE = "ville";
    private static final String COLUMN_ROLE = "role";
    // Colonnes spécifiques Etudiant
    private static final String COLUMN_SCORE_ECO = "scoreEco";
    private static final String COLUMN_NIVEAU = "niveau";
    private static final String COLUMN_SPECIALITE = "specialite";
    // Colonnes spécifiques Enseignant
    private static final String COLUMN_DEPARTEMENT = "departement";
    private static final String COLUMN_GRADE = "grade";
    // Colonnes spécifiques Agent
    private static final String COLUMN_SERVICE = "service";
    private static final String COLUMN_NUMERO_AGENT = "numeroAgent";

    // Table Defis
    private static final String TABLE_DEFIS = "defis";
    private static final String COLUMN_DEFI_ID = "id";
    private static final String COLUMN_DEFI_NOM = "nom";
    private static final String COLUMN_DEFI_DESCRIPTION = "description";
    private static final String COLUMN_DEFI_POINTS = "points";
    private static final String COLUMN_DEFI_DATE_DEBUT = "dateDebut";
    private static final String COLUMN_DEFI_DATE_FIN = "dateFin";
    private static final String COLUMN_DEFI_ID_CREATEUR = "idCreateur";
    private static final String COLUMN_DEFI_STATUT = "statut";

    // Table Participation Defis
    private static final String TABLE_PARTICIPATION_DEFIS = "participation_defis";
    private static final String COLUMN_PART_ID = "id";
    private static final String COLUMN_PART_ID_ETUDIANT = "idEtudiant";
    private static final String COLUMN_PART_ID_DEFI = "idDefi";
    private static final String COLUMN_PART_DATE = "dateParticipation";
    private static final String COLUMN_PART_COMPLETE = "estComplete";

    // Table Covoiturages
    private static final String TABLE_COVOITURAGES = "covoiturages";
    private static final String COLUMN_COV_ID = "id";
    private static final String COLUMN_COV_ID_CONDUCTEUR = "idConducteur";
    private static final String COLUMN_COV_NOM_CONDUCTEUR = "nomConducteur";
    private static final String COLUMN_COV_DEPART = "depart";
    private static final String COLUMN_COV_DESTINATION = "destination";
    private static final String COLUMN_COV_DATE = "date";
    private static final String COLUMN_COV_HEURE = "heure";
    private static final String COLUMN_COV_PLACES_DISPO = "placesDisponibles";
    private static final String COLUMN_COV_PLACES_TOTAL = "placesTotal";
    private static final String COLUMN_COV_PARTICIPANTS = "participants";

    // Table Evenements
    private static final String TABLE_EVENEMENTS = "evenements";
    private static final String COLUMN_EVT_ID = "id";
    private static final String COLUMN_EVT_TITRE = "titre";
    private static final String COLUMN_EVT_DESCRIPTION = "description";
    private static final String COLUMN_EVT_DATE = "date";
    private static final String COLUMN_EVT_HEURE = "heure";
    private static final String COLUMN_EVT_LIEU = "lieu";
    private static final String COLUMN_EVT_CAPACITE_MAX = "capaciteMax";
    private static final String COLUMN_EVT_ID_ORGANISATEUR = "idOrganisateur";
    private static final String COLUMN_EVT_PARTICIPANTS = "participants";

    // Table Consommations
    private static final String TABLE_CONSOMMATIONS = "consommations";
    private static final String COLUMN_CONSO_ID = "id";
    private static final String COLUMN_CONSO_TYPE = "type";
    private static final String COLUMN_CONSO_QUANTITE = "quantite";
    private static final String COLUMN_CONSO_UNITE = "unite";
    private static final String COLUMN_CONSO_DATE = "date";
    private static final String COLUMN_CONSO_BATIMENT = "batiment";
    private static final String COLUMN_CONSO_ID_AGENT = "idAgent";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Création de la table users (polymorphe)
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NOM + " TEXT,"
                + COLUMN_PRENOM + " TEXT,"
                + COLUMN_EMAIL + " TEXT UNIQUE,"
                + COLUMN_PASSWORD + " TEXT,"
                + COLUMN_DATE_NAISSANCE + " TEXT,"
                + COLUMN_VILLE + " TEXT,"
                + COLUMN_ROLE + " TEXT CHECK(" + COLUMN_ROLE
                + " IN ('Etudiant', 'Enseignant', 'Agent Administratif', 'Admin')),"
                + COLUMN_SCORE_ECO + " INTEGER DEFAULT 0,"
                + COLUMN_NIVEAU + " TEXT,"
                + COLUMN_SPECIALITE + " TEXT,"
                + COLUMN_DEPARTEMENT + " TEXT,"
                + COLUMN_GRADE + " TEXT,"
                + COLUMN_SERVICE + " TEXT,"
                + COLUMN_NUMERO_AGENT + " TEXT"
                + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Création de la table defis
        String CREATE_DEFIS_TABLE = "CREATE TABLE " + TABLE_DEFIS + "("
                + COLUMN_DEFI_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_DEFI_NOM + " TEXT,"
                + COLUMN_DEFI_DESCRIPTION + " TEXT,"
                + COLUMN_DEFI_POINTS + " INTEGER,"
                + COLUMN_DEFI_DATE_DEBUT + " TEXT,"
                + COLUMN_DEFI_DATE_FIN + " TEXT,"
                + COLUMN_DEFI_ID_CREATEUR + " INTEGER,"
                + COLUMN_DEFI_STATUT + " TEXT DEFAULT 'Actif',"
                + "FOREIGN KEY(" + COLUMN_DEFI_ID_CREATEUR + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_ID + ")"
                + ")";
        db.execSQL(CREATE_DEFIS_TABLE);

        // Création de la table participation_defis
        String CREATE_PARTICIPATION_TABLE = "CREATE TABLE " + TABLE_PARTICIPATION_DEFIS + "("
                + COLUMN_PART_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_PART_ID_ETUDIANT + " INTEGER,"
                + COLUMN_PART_ID_DEFI + " INTEGER,"
                + COLUMN_PART_DATE + " TEXT,"
                + COLUMN_PART_COMPLETE + " INTEGER DEFAULT 0,"
                + "FOREIGN KEY(" + COLUMN_PART_ID_ETUDIANT + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_ID + "),"
                + "FOREIGN KEY(" + COLUMN_PART_ID_DEFI + ") REFERENCES " + TABLE_DEFIS + "(" + COLUMN_DEFI_ID + ")"
                + ")";
        db.execSQL(CREATE_PARTICIPATION_TABLE);

        // Création de la table covoiturages
        String CREATE_COVOITURAGES_TABLE = "CREATE TABLE " + TABLE_COVOITURAGES + "("
                + COLUMN_COV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_COV_ID_CONDUCTEUR + " INTEGER,"
                + COLUMN_COV_NOM_CONDUCTEUR + " TEXT,"
                + COLUMN_COV_DEPART + " TEXT,"
                + COLUMN_COV_DESTINATION + " TEXT,"
                + COLUMN_COV_DATE + " TEXT,"
                + COLUMN_COV_HEURE + " TEXT,"
                + COLUMN_COV_PLACES_DISPO + " INTEGER,"
                + COLUMN_COV_PLACES_TOTAL + " INTEGER,"
                + COLUMN_COV_PARTICIPANTS + " TEXT,"
                + "FOREIGN KEY(" + COLUMN_COV_ID_CONDUCTEUR + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_ID + ")"
                + ")";
        db.execSQL(CREATE_COVOITURAGES_TABLE);

        // Création de la table evenements
        String CREATE_EVENEMENTS_TABLE = "CREATE TABLE " + TABLE_EVENEMENTS + "("
                + COLUMN_EVT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_EVT_TITRE + " TEXT,"
                + COLUMN_EVT_DESCRIPTION + " TEXT,"
                + COLUMN_EVT_DATE + " TEXT,"
                + COLUMN_EVT_HEURE + " TEXT,"
                + COLUMN_EVT_LIEU + " TEXT,"
                + COLUMN_EVT_CAPACITE_MAX + " INTEGER,"
                + COLUMN_EVT_ID_ORGANISATEUR + " INTEGER,"
                + COLUMN_EVT_PARTICIPANTS + " TEXT,"
                + "FOREIGN KEY(" + COLUMN_EVT_ID_ORGANISATEUR + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_ID + ")"
                + ")";
        db.execSQL(CREATE_EVENEMENTS_TABLE);

        // Création de la table consommations
        String CREATE_CONSOMMATIONS_TABLE = "CREATE TABLE " + TABLE_CONSOMMATIONS + "("
                + COLUMN_CONSO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_CONSO_TYPE + " TEXT,"
                + COLUMN_CONSO_QUANTITE + " REAL,"
                + COLUMN_CONSO_UNITE + " TEXT,"
                + COLUMN_CONSO_DATE + " TEXT,"
                + COLUMN_CONSO_BATIMENT + " TEXT,"
                + COLUMN_CONSO_ID_AGENT + " INTEGER,"
                + "FOREIGN KEY(" + COLUMN_CONSO_ID_AGENT + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_ID + ")"
                + ")";
        db.execSQL(CREATE_CONSOMMATIONS_TABLE);

        // Insertion de l'admin par défaut
        Admin admin = new Admin();
        addUser(db, admin);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Suppression des tables existantes
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONSOMMATIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENEMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COVOITURAGES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PARTICIPATION_DEFIS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DEFIS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // ==================== MÉTHODES CRUD USERS ====================

    /**
     * Ajouter un utilisateur (polymorphe)
     */
    public long addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        long result = addUser(db, user);
        db.close();
        return result;
    }

    private long addUser(SQLiteDatabase db, User user) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOM, user.getNom());
        values.put(COLUMN_PRENOM, user.getPrenom());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_PASSWORD, user.getPassword());
        values.put(COLUMN_DATE_NAISSANCE, user.getDateNaissance());
        values.put(COLUMN_VILLE, user.getVille());
        values.put(COLUMN_ROLE, user.getRole());

        // Ajout des colonnes spécifiques selon le type
        if (user instanceof Etudiant) {
            Etudiant etudiant = (Etudiant) user;
            values.put(COLUMN_SCORE_ECO, etudiant.getScoreEco());
            values.put(COLUMN_NIVEAU, etudiant.getNiveau());
            values.put(COLUMN_SPECIALITE, etudiant.getSpecialite());
        } else if (user instanceof Enseignant) {
            Enseignant enseignant = (Enseignant) user;
            values.put(COLUMN_DEPARTEMENT, enseignant.getDepartement());
            values.put(COLUMN_GRADE, enseignant.getGrade());
        } else if (user instanceof AgentAdministratif) {
            AgentAdministratif agent = (AgentAdministratif) user;
            values.put(COLUMN_SERVICE, agent.getService());
            values.put(COLUMN_NUMERO_AGENT, agent.getNumeroAgent());
        }

        return db.insert(TABLE_USERS, null, values);
    }

    /**
     * Récupérer un utilisateur par email et password (connexion)
     * Retourne l'instance correcte selon le rôle
     */
    public User getUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        String query = "SELECT * FROM " + TABLE_USERS + " WHERE "
                + COLUMN_EMAIL + " = ? AND " + COLUMN_PASSWORD + " = ?";

        Cursor cursor = db.rawQuery(query, new String[] { email, password });

        if (cursor.moveToFirst()) {
            user = createUserFromCursor(cursor);
        }

        cursor.close();
        db.close();
        return user;
    }

    /**
     * Récupérer un utilisateur par ID
     */
    public User getUserById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[] { String.valueOf(id) });

        if (cursor.moveToFirst()) {
            user = createUserFromCursor(cursor);
        }

        cursor.close();
        db.close();
        return user;
    }

    /**
     * Créer une instance User correcte depuis un Cursor
     */
    private User createUserFromCursor(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
        String nom = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOM));
        String prenom = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRENOM));
        String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
        String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
        String dateNaissance = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE_NAISSANCE));
        String ville = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_VILLE));
        String role = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROLE));

        User user = null;

        switch (role) {
            case "Etudiant":
                int scoreEco = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE_ECO));
                String niveau = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NIVEAU));
                String specialite = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SPECIALITE));
                user = new Etudiant(id, nom, prenom, email, password, dateNaissance, ville, scoreEco, niveau,
                        specialite);
                break;

            case "Enseignant":
                String departement = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEPARTEMENT));
                String grade = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GRADE));
                user = new Enseignant(id, nom, prenom, email, password, dateNaissance, ville, departement, grade);
                break;

            case "Agent Administratif":
                String service = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE));
                String numeroAgent = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NUMERO_AGENT));
                user = new AgentAdministratif(id, nom, prenom, email, password, dateNaissance, ville, service,
                        numeroAgent);
                break;

            case "Admin":
                user = new Admin(id);
                break;
        }

        return user;
    }

    /**
     * Récupérer tous les utilisateurs par rôle
     */
    public List<User> getAllUsersByRole(String role) {
        List<User> userList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_ROLE + " = ?";
        Cursor cursor = db.rawQuery(query, new String[] { role });

        if (cursor.moveToFirst()) {
            do {
                User user = createUserFromCursor(cursor);
                if (user != null) {
                    userList.add(user);
                }
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return userList;
    }

    /**
     * Vérifier si un email existe déjà
     */
    public boolean emailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_EMAIL + " = ?";
        Cursor cursor = db.rawQuery(query, new String[] { email });

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    /**
     * Mettre à jour un utilisateur
     */
    public int updateUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NOM, user.getNom());
        values.put(COLUMN_PRENOM, user.getPrenom());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_PASSWORD, user.getPassword());
        values.put(COLUMN_DATE_NAISSANCE, user.getDateNaissance());
        values.put(COLUMN_VILLE, user.getVille());

        if (user instanceof Etudiant) {
            Etudiant etudiant = (Etudiant) user;
            values.put(COLUMN_SCORE_ECO, etudiant.getScoreEco());
            values.put(COLUMN_NIVEAU, etudiant.getNiveau());
            values.put(COLUMN_SPECIALITE, etudiant.getSpecialite());
        } else if (user instanceof Enseignant) {
            Enseignant enseignant = (Enseignant) user;
            values.put(COLUMN_DEPARTEMENT, enseignant.getDepartement());
            values.put(COLUMN_GRADE, enseignant.getGrade());
        } else if (user instanceof AgentAdministratif) {
            AgentAdministratif agent = (AgentAdministratif) user;
            values.put(COLUMN_SERVICE, agent.getService());
            values.put(COLUMN_NUMERO_AGENT, agent.getNumeroAgent());
        }

        int result = db.update(TABLE_USERS, values, COLUMN_ID + " = ?",
                new String[] { String.valueOf(user.getId()) });
        db.close();
        return result;
    }

    /**
     * Supprimer un utilisateur
     */
    public void deleteUser(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_USERS, COLUMN_ID + " = ?", new String[] { String.valueOf(id) });
        db.close();
    }

    // ==================== MÉTHODES CRUD DEFIS ====================

    /**
     * Ajouter un défi
     */
    public long addDefi(Defi defi) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_DEFI_NOM, defi.getNom());
        values.put(COLUMN_DEFI_DESCRIPTION, defi.getDescription());
        values.put(COLUMN_DEFI_POINTS, defi.getPoints());
        values.put(COLUMN_DEFI_DATE_DEBUT, defi.getDateDebut());
        values.put(COLUMN_DEFI_DATE_FIN, defi.getDateFin());
        values.put(COLUMN_DEFI_ID_CREATEUR, defi.getIdCreateur());
        values.put(COLUMN_DEFI_STATUT, defi.getStatut());

        long result = db.insert(TABLE_DEFIS, null, values);
        db.close();
        return result;
    }

    /**
     * Récupérer tous les défis
     */
    public List<Defi> getAllDefis() {
        List<Defi> defiList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_DEFIS;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Defi defi = new Defi(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getInt(6),
                        cursor.getString(7));
                defiList.add(defi);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return defiList;
    }

    /**
     * Récupérer les défis actifs
     */
    public List<Defi> getDefisActifs() {
        List<Defi> defiList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_DEFIS + " WHERE " + COLUMN_DEFI_STATUT + " = 'Actif'";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Defi defi = new Defi(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getInt(6),
                        cursor.getString(7));
                defiList.add(defi);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return defiList;
    }

    /**
     * Participer à un défi
     */
    public void participerDefi(int idEtudiant, int idDefi) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_PART_ID_ETUDIANT, idEtudiant);
        values.put(COLUMN_PART_ID_DEFI, idDefi);
        values.put(COLUMN_PART_DATE, java.text.DateFormat.getDateInstance().format(new java.util.Date()));
        values.put(COLUMN_PART_COMPLETE, 0);

        db.insert(TABLE_PARTICIPATION_DEFIS, null, values);
        db.close();
    }

    /**
     * Supprimer un défi
     */
    public void deleteDefi(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_DEFIS, COLUMN_DEFI_ID + " = ?", new String[] { String.valueOf(id) });
        db.close();
    }

    // ==================== MÉTHODES CRUD COVOITURAGES ====================

    /**
     * Ajouter un covoiturage
     */
    public long addCovoiturage(Covoiturage covoiturage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_COV_ID_CONDUCTEUR, covoiturage.getIdConducteur());
        values.put(COLUMN_COV_NOM_CONDUCTEUR, covoiturage.getNomConducteur());
        values.put(COLUMN_COV_DEPART, covoiturage.getDepart());
        values.put(COLUMN_COV_DESTINATION, covoiturage.getDestination());
        values.put(COLUMN_COV_DATE, covoiturage.getDate());
        values.put(COLUMN_COV_HEURE, covoiturage.getHeure());
        values.put(COLUMN_COV_PLACES_DISPO, covoiturage.getPlacesDisponibles());
        values.put(COLUMN_COV_PLACES_TOTAL, covoiturage.getPlacesTotal());
        values.put(COLUMN_COV_PARTICIPANTS, covoiturage.getParticipants());

        long result = db.insert(TABLE_COVOITURAGES, null, values);
        db.close();
        return result;
    }

    /**
     * Récupérer tous les covoiturages
     */
    public List<Covoiturage> getAllCovoiturages() {
        List<Covoiturage> covoiturageList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_COVOITURAGES;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Covoiturage cov = new Covoiturage(
                        cursor.getInt(0),
                        cursor.getInt(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getInt(7),
                        cursor.getInt(8),
                        cursor.getString(9));
                covoiturageList.add(cov);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return covoiturageList;
    }

    /**
     * Mettre à jour un covoiturage
     */
    public int updateCovoiturage(Covoiturage covoiturage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_COV_PLACES_DISPO, covoiturage.getPlacesDisponibles());
        values.put(COLUMN_COV_PARTICIPANTS, covoiturage.getParticipants());

        int result = db.update(TABLE_COVOITURAGES, values, COLUMN_COV_ID + " = ?",
                new String[] { String.valueOf(covoiturage.getId()) });
        db.close();
        return result;
    }

    /**
     * Supprimer un covoiturage
     */
    public void deleteCovoiturage(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_COVOITURAGES, COLUMN_COV_ID + " = ?", new String[] { String.valueOf(id) });
        db.close();
    }

    // ==================== MÉTHODES CRUD EVENEMENTS ====================

    /**
     * Ajouter un événement
     */
    public long addEvenement(Evenement evenement) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_EVT_TITRE, evenement.getTitre());
        values.put(COLUMN_EVT_DESCRIPTION, evenement.getDescription());
        values.put(COLUMN_EVT_DATE, evenement.getDate());
        values.put(COLUMN_EVT_HEURE, evenement.getHeure());
        values.put(COLUMN_EVT_LIEU, evenement.getLieu());
        values.put(COLUMN_EVT_CAPACITE_MAX, evenement.getCapaciteMax());
        values.put(COLUMN_EVT_ID_ORGANISATEUR, evenement.getIdOrganisateur());
        values.put(COLUMN_EVT_PARTICIPANTS, evenement.getParticipants());

        long result = db.insert(TABLE_EVENEMENTS, null, values);
        db.close();
        return result;
    }

    /**
     * Récupérer tous les événements
     */
    public List<Evenement> getAllEvenements() {
        List<Evenement> evenementList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_EVENEMENTS;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Evenement evt = new Evenement(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getInt(6),
                        cursor.getInt(7),
                        cursor.getString(8));
                evenementList.add(evt);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return evenementList;
    }

    /**
     * Mettre à jour un événement
     */
    public int updateEvenement(Evenement evenement) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_EVT_PARTICIPANTS, evenement.getParticipants());

        int result = db.update(TABLE_EVENEMENTS, values, COLUMN_EVT_ID + " = ?",
                new String[] { String.valueOf(evenement.getId()) });
        db.close();
        return result;
    }

    /**
     * Supprimer un événement
     */
    public void deleteEvenement(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_EVENEMENTS, COLUMN_EVT_ID + " = ?", new String[] { String.valueOf(id) });
        db.close();
    }

    // ==================== MÉTHODES CRUD CONSOMMATIONS ====================

    /**
     * Ajouter une consommation
     */
    public long addConsommation(Consommation consommation) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_CONSO_TYPE, consommation.getType());
        values.put(COLUMN_CONSO_QUANTITE, consommation.getQuantite());
        values.put(COLUMN_CONSO_UNITE, consommation.getUnite());
        values.put(COLUMN_CONSO_DATE, consommation.getDate());
        values.put(COLUMN_CONSO_BATIMENT, consommation.getBatiment());
        values.put(COLUMN_CONSO_ID_AGENT, consommation.getIdAgent());

        long result = db.insert(TABLE_CONSOMMATIONS, null, values);
        db.close();
        return result;
    }

    /**
     * Récupérer toutes les consommations
     */
    public List<Consommation> getAllConsommations() {
        List<Consommation> consommationList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_CONSOMMATIONS;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Consommation conso = new Consommation(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getDouble(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getInt(6));
                consommationList.add(conso);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return consommationList;
    }
}