package model;

/**
 * COUCHE MODÈLE — Employe.java
 *
 * Représente un employé de l'entreprise.
 * Cette classe contient UNIQUEMENT les données et les calculs
 * directement liés à un employé (pas de logique métier globale ici).
 */
public class Employe {

    // ── Attributs privés (encapsulation : on ne peut pas y accéder directement) ──
    private String matricule;    // Identifiant unique (ex: "EMP001")
    private String nom;          // Nom de famille
    private String prenom;       // Prénom
    private String departement;  // Département de rattachement
    private double salaireBrut;  // Salaire brut mensuel en FCFA

    // Taux de charges sociales : 22% du salaire brut
    private static final double TAUX_CHARGES = 0.22;

    // ─────────────────────────────────────────────────────────────────────
    // CONSTRUCTEUR : initialise tous les attributs en une seule fois
    // ─────────────────────────────────────────────────────────────────────
    public Employe(String matricule, String nom, String prenom,
                   String departement, double salaireBrut) {
        this.matricule   = matricule;
        this.nom         = nom;
        this.prenom      = prenom;
        this.departement = departement;
        this.salaireBrut = salaireBrut;
    }

    // ─────────────────────────────────────────────────────────────────────
    // GETTERS : seul moyen d'accéder aux attributs depuis l'extérieur
    // Pas de setters = objet immuable après création (bonne pratique)
    // ─────────────────────────────────────────────────────────────────────
    public String getMatricule()   { return matricule;   }
    public String getNom()         { return nom;         }
    public String getPrenom()      { return prenom;      }
    public String getDepartement() { return departement; }
    public double getSalaireBrut() { return salaireBrut; }

    // ─────────────────────────────────────────────────────────────────────
    // MÉTHODE : calculerSalaireNet()
    // Formule : salaire net = salaire brut - (salaire brut × 22%)
    //         = salaire brut × (1 - 0.22)
    //         = salaire brut × 0.78
    // ─────────────────────────────────────────────────────────────────────
    public double calculerSalaireNet() {
        return salaireBrut * (1 - TAUX_CHARGES);
    }

    // ─────────────────────────────────────────────────────────────────────
    // MÉTHODE : afficher()
    // Affiche la fiche complète de l'employé dans la console
    // (int) permet d'afficher des nombres entiers sans décimales
    // ─────────────────────────────────────────────────────────────────────
    public void afficher() {
        double charges    = salaireBrut * TAUX_CHARGES;
        double salaireNet = calculerSalaireNet();

        System.out.println("===== FICHE EMPLOYÉ =====");
        System.out.println("Matricule    : " + matricule);
        System.out.println("Nom          : " + nom);
        System.out.println("Prénom       : " + prenom);
        System.out.println("Département  : " + departement);
        System.out.println("Salaire brut : " + (int) salaireBrut + " F");
        System.out.println("Charges (22%): " + (int) charges    + " F");
        System.out.println("Salaire net  : " + (int) salaireNet + " F");
        System.out.println("=========================");
    }
}
