package service;

import model.Employe;
import repository.EmployeRepository;

/**
 * COUCHE SERVICE — EmployeService.java
 *
 * Rôle : contenir TOUTE la logique métier de l'application.
 * → Valide les données avant de les enregistrer
 * → Coordonne les opérations entre la présentation et le repository
 * → Ne sait pas comment les données sont affichées (pas de Scanner ici)
 * → Ne sait pas comment les données sont stockées (délègue au repository)
 */
public class EmployeService {

    // Le service a besoin du repository pour accéder aux données
    // C'est le principe de la "composition" : on inclut ce dont on a besoin
    private EmployeRepository repository;

    // ─────────────────────────────────────────────────────────────────────
    // CONSTRUCTEUR : crée le repository interne
    // ─────────────────────────────────────────────────────────────────────
    public EmployeService() {
        this.repository = new EmployeRepository();
    }

    // ─────────────────────────────────────────────────────────────────────
    // inscrireEmploye() : valide les données puis enregistre l'employé
    //
    // C'est ici que sont toutes les règles de validation (logique métier).
    // Si une règle est violée → message d'erreur + on n'enregistre pas.
    // ─────────────────────────────────────────────────────────────────────
    public void inscrireEmploye(String matricule, String nom, String prenom,
                                String departement, double salaireBrut) {

        // ── Règle 1 : Le matricule ne doit pas être vide ─────────────────
        if (matricule == null || matricule.trim().isEmpty()) {
            System.out.println("❌ Erreur : le matricule ne peut pas être vide.");
            return;
        }

        // ── Règle 2 : Le matricule ne doit pas déjà exister ─────────────
        // On demande au repository si un employé avec ce matricule existe
        if (repository.rechercherParMatricule(matricule) != null) {
            System.out.println("❌ Erreur : le matricule '" + matricule 
                               + "' est déjà utilisé par un autre employé.");
            return;
        }

        // ── Règle 3 : Le nom ne doit pas être vide ───────────────────────
        if (nom == null || nom.trim().isEmpty()) {
            System.out.println("❌ Erreur : le nom ne peut pas être vide.");
            return;
        }

        // ── Règle 4 : Le prénom ne doit pas être vide ────────────────────
        if (prenom == null || prenom.trim().isEmpty()) {
            System.out.println("❌ Erreur : le prénom ne peut pas être vide.");
            return;
        }

        // ── Règle 5 : Le salaire doit être strictement positif ───────────
        if (salaireBrut <= 0) {
            System.out.println("❌ Erreur : le salaire brut doit être supérieur à 0. "
                               + "Valeur reçue : " + salaireBrut);
            return;
        }

        // ── Toutes les règles sont respectées : on crée et enregistre ────
        Employe nouvelEmploye = new Employe(matricule.trim(), nom.trim(),
                                            prenom.trim(), departement, salaireBrut);
        repository.ajouter(nouvelEmploye);
        System.out.println("✔ Employé enregistré avec succès.");
    }

    // ─────────────────────────────────────────────────────────────────────
    // afficherTousLesEmployes() : liste complète des employés
    // ─────────────────────────────────────────────────────────────────────
    public void afficherTousLesEmployes() {
        Employe[] liste = repository.listerTous();

        if (liste.length == 0) {
            System.out.println("ℹ️  Aucun employé enregistré pour le moment.");
            return;
        }

        System.out.println("\n===== LISTE DES EMPLOYÉS (" + liste.length + ") =====");
        for (Employe emp : liste) {
            emp.afficher();   // Appel de la méthode afficher() du modèle
            System.out.println(); // Ligne vide entre chaque fiche
        }
    }

    // ─────────────────────────────────────────────────────────────────────
    // rechercherEtAfficher() : cherche un employé et affiche sa fiche
    // ─────────────────────────────────────────────────────────────────────
    public void rechercherEtAfficher(String matricule) {
        // On demande au repository de chercher l'employé
        Employe emp = repository.rechercherParMatricule(matricule);

        if (emp == null) {
            // Employé non trouvé
            System.out.println("❌ Aucun employé trouvé avec le matricule : " + matricule);
        } else {
            // Employé trouvé : on affiche sa fiche
            emp.afficher();
        }
    }

    // ─────────────────────────────────────────────────────────────────────
    // afficherStatistiques() : résumé chiffré de tous les employés
    // ─────────────────────────────────────────────────────────────────────
    public void afficherStatistiques() {
        int total = repository.compter();

        if (total == 0) {
            System.out.println("ℹ️  Aucune statistique disponible (aucun employé enregistré).");
            return;
        }

        Employe[] liste = repository.listerTous();

        // Calcul de la somme des salaires bruts et nets
        double totalBrut = 0;
        double totalNet  = 0;

        for (Employe emp : liste) {
            totalBrut += emp.getSalaireBrut();
            totalNet  += emp.calculerSalaireNet();
        }

        // Calcul des moyennes
        double moyenneBrut = totalBrut / total;
        double moyenneNet  = totalNet  / total;

        System.out.println("\n===== STATISTIQUES =====");
        System.out.println("Nombre d'employés      : " + total);
        System.out.println("Salaire brut moyen     : " + (int) moyenneBrut + " F");
        System.out.println("Salaire net moyen      : " + (int) moyenneNet  + " F");
        System.out.println("========================");
    }
}
