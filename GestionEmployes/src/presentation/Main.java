package presentation;

import service.EmployeService;
import java.util.Scanner;

/**
 * COUCHE PRÉSENTATION — Main.java
 *
 * Rôle UNIQUE : interagir avec l'utilisateur.
 * → Affiche les menus
 * → Lit les saisies clavier (Scanner)
 * → Délègue TOUT le travail à EmployeService
 * → ZÉRO logique métier ici (pas de calculs, pas de validations)
 */
public class Main {

    public static void main(String[] args) {

        // Scanner lit les saisies au clavier (System.in = entrée standard)
        Scanner scanner = new Scanner(System.in);

        // On crée LE service : toutes les opérations passent par lui
        EmployeService service = new EmployeService();

        int choix = 0; // Choix de l'utilisateur dans le menu

        System.out.println("Bienvenue dans l'application de gestion des employés.");

        // ── Boucle principale : tourne jusqu'à ce que l'utilisateur choisisse 5 ──
        do {
            afficherMenu(); // Affiche le menu à chaque itération

            // Lecture du choix utilisateur avec gestion d'erreur de saisie
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                scanner.nextLine(); // Consomme le retour à la ligne restant
            } else {
                scanner.nextLine(); // Consomme la saisie invalide
                choix = -1;        // Valeur invalide pour déclencher le message d'erreur
            }

            // ── Traitement du choix ───────────────────────────────────────
            switch (choix) {

                case 1:
                    // ── Option 1 : Ajouter un employé ────────────────────
                    System.out.println("\n=== Ajout d'un employé ===");

                    System.out.print("Matricule    : ");
                    String matricule = scanner.nextLine().trim();

                    System.out.print("Nom          : ");
                    String nom = scanner.nextLine().trim();

                    System.out.print("Prénom       : ");
                    String prenom = scanner.nextLine().trim();

                    System.out.print("Département  : ");
                    String departement = scanner.nextLine().trim();

                    System.out.print("Salaire brut : ");
                    double salaireBrut = 0;

                    // Gestion d'une saisie non numérique pour le salaire
                    if (scanner.hasNextDouble()) {
                        salaireBrut = scanner.nextDouble();
                        scanner.nextLine(); // Consomme le retour à la ligne
                    } else {
                        System.out.println("❌ Erreur : veuillez saisir un nombre valide pour le salaire.");
                        scanner.nextLine(); // Vide le buffer
                        break;
                    }

                    // On délègue tout au service : pas de logique ici !
                    service.inscrireEmploye(matricule, nom, prenom, departement, salaireBrut);
                    break;

                case 2:
                    // ── Option 2 : Afficher tous les employés ─────────────
                    service.afficherTousLesEmployes();
                    break;

                case 3:
                    // ── Option 3 : Rechercher par matricule ───────────────
                    System.out.println("\n=== Recherche ===");
                    System.out.print("Matricule à rechercher : ");
                    String matriculeRecherche = scanner.nextLine().trim();
                    service.rechercherEtAfficher(matriculeRecherche);
                    break;

                case 4:
                    // ── Option 4 : Statistiques ───────────────────────────
                    service.afficherStatistiques();
                    break;

                case 5:
                    // ── Option 5 : Quitter ────────────────────────────────
                    System.out.println("\nAu revoir ! À bientôt.");
                    break;

                default:
                    // ── Choix invalide ────────────────────────────────────
                    System.out.println("❌ Choix invalide. Veuillez entrer un nombre entre 1 et 5.");
                    break;
            }

        } while (choix != 5); // On continue tant que l'utilisateur ne choisit pas "Quitter"

        scanner.close(); // Bonne pratique : fermer le Scanner en fin de programme
    }

    // ─────────────────────────────────────────────────────────────────────
    // afficherMenu() : méthode privée qui affiche le menu principal
    // Séparée pour ne pas alourdir la méthode main()
    // ─────────────────────────────────────────────────────────────────────
    private static void afficherMenu() {
        System.out.println("\n===== GESTION DES EMPLOYÉS =====");
        System.out.println("1. Ajouter un employé");
        System.out.println("2. Afficher tous les employés");
        System.out.println("3. Rechercher un employé par matricule");
        System.out.println("4. Afficher les statistiques");
        System.out.println("5. Quitter");
        System.out.println("================================");
        System.out.print("Votre choix : ");
    }
}
