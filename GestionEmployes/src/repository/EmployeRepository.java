package repository;

import model.Employe;
import java.util.ArrayList;

/**
 * COUCHE DÉPÔT — EmployeRepository.java
 *
 * Rôle UNIQUE : stocker et récupérer les données des employés.
 * → PAS de validation ici (c'est le rôle du service)
 * → PAS d'affichage de menus ici (c'est le rôle de Main)
 *
 * En entreprise, cette couche parlerait à une vraie base de données
 * (PostgreSQL, MySQL...). Ici, on simule avec un ArrayList en mémoire.
 */
public class EmployeRepository {

    // ArrayList = liste dynamique qui grandit automatiquement
    // Limité ici à 10 employés maximum comme demandé dans l'énoncé
    private ArrayList<Employe> employes;
    private static final int CAPACITE_MAX = 10;

    // ─────────────────────────────────────────────────────────────────────
    // CONSTRUCTEUR : initialise la liste vide
    // ─────────────────────────────────────────────────────────────────────
    public EmployeRepository() {
        this.employes = new ArrayList<>();
    }

    // ─────────────────────────────────────────────────────────────────────
    // ajouter() : insère un employé dans la liste
    // Vérifie d'abord que la capacité max n'est pas atteinte
    // ─────────────────────────────────────────────────────────────────────
    public void ajouter(Employe e) {
        if (employes.size() >= CAPACITE_MAX) {
            // Message d'erreur si la liste est pleine
            System.out.println("❌ Erreur : capacité maximale atteinte (" 
                               + CAPACITE_MAX + " employés). Impossible d'ajouter.");
            return; // On sort de la méthode sans ajouter
        }
        employes.add(e);
    }

    // ─────────────────────────────────────────────────────────────────────
    // listerTous() : retourne tous les employés sous forme de tableau
    // toArray(new Employe[0]) convertit l'ArrayList en tableau Employe[]
    // ─────────────────────────────────────────────────────────────────────
    public Employe[] listerTous() {
        return employes.toArray(new Employe[0]);
    }

    // ─────────────────────────────────────────────────────────────────────
    // rechercherParMatricule() : trouve un employé par son matricule
    // Retourne null si aucun employé ne correspond (géré dans le service)
    // ─────────────────────────────────────────────────────────────────────
    public Employe rechercherParMatricule(String matricule) {
        for (Employe emp : employes) {
            // equalsIgnoreCase = compare sans tenir compte des majuscules
            if (emp.getMatricule().equalsIgnoreCase(matricule)) {
                return emp; // Trouvé : on retourne l'employé
            }
        }
        return null; // Pas trouvé
    }

    // ─────────────────────────────────────────────────────────────────────
    // compter() : retourne le nombre total d'employés enregistrés
    // ─────────────────────────────────────────────────────────────────────
    public int compter() {
        return employes.size();
    }
}
