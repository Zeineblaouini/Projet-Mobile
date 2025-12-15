package com.example.covoituragecampus.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.covoiturationcampus.model.Trajet;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import java.util.ArrayList;
import java.util.List;

public class TrajetRepository {

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final MutableLiveData<List<Trajet>> trajetsLiveData = new MutableLiveData<>();

    // Récupère les trajets en temps réel
    public LiveData<List<Trajet>> getTrajets() {
        db.collection("trajets")
                .orderBy("dateHeureDepart", Query.Direction.ASCENDING) // Trie par date de départ
                .addSnapshotListener((snapshots, e) -> {
                    if (e != null) {
                        // Gérer l'erreur
                        return;
                    }

                    List<Trajet> trajets = new ArrayList<>();
                    if (snapshots != null) {
                        for (DocumentSnapshot doc : snapshots) {
                            Trajet trajet = doc.toObject(Trajet.class);
                            if (trajet != null) {
                                trajet.setId(doc.getId());
                                trajets.add(trajet);
                            }
                        }
                    }
                    trajetsLiveData.setValue(trajets); // Met à jour le LiveData
                });
        return trajetsLiveData;
    }

    // Crée un nouveau trajet
    public void createTrajet(Trajet trajet) {
        db.collection("trajets").add(trajet);
    }

    // Réserve un trajet (utilise une transaction pour la sécurité)
    public void reserverPlace(String trajetId, OnReservationListener listener) {
        db.collection("trajets").document(trajetId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        Trajet trajet = documentSnapshot.toObject(Trajet.class);
                        if (trajet != null && trajet.getPlacesDisponibles() > 0) {
                            // Utiliser une transaction pour éviter les conflits
                            db.runTransaction(transaction -> {
                                Trajet freshTrajet = transaction.get(db.collection("trajets").document(trajetId)).toObject(Trajet.class);
                                if (freshTrajet.getPlacesDisponibles() > 0) {
                                    freshTrajet.setPlacesReservees(freshTrajet.getPlacesReservees() + 1);
                                    if (freshTrajet.getPlacesDisponibles() == 0) {
                                        freshTrajet.setStatut("COMPLET");
                                    }
                                    transaction.update(db.collection("trajets").document(trajetId), "placesReservees", freshTrajet.getPlacesReservees());
                                    transaction.update(db.collection("trajets").document(trajetId), "statut", freshTrajet.getStatut());
                                    return true; // Succès
                                }
                                return false; // Échec, plus de places
                            }).addOnSuccessListener(aBoolean -> {
                                if (aBoolean) {
                                    listener.onSuccess();
                                } else {
                                    listener.onFailure("Désolé, il n'y a plus de places.");
                                }
                            }).addOnFailureListener(e -> listener.onFailure(e.getMessage()));
                        } else {
                            listener.onFailure("Ce trajet est complet.");
                        }
                    }
                });
    }

    // Interface pour communiquer le résultat de la réservation
    public interface OnReservationListener {
        void onSuccess();
        void onFailure(String errorMessage);
    }
}
