# Gestion des Employés - Application Java Console

## Architecture en Couches

### 5.1 Schéma d'Architecture

```
Couche Présentation (presentation) — Main.java
↓
Couche Service (service) — EmployeService.java
↓
Couche Dépôt (repository) — EmployeRepository.java
↓
Couche Modèle (model) — Employe.java
```

**Rôle de chaque couche :**

- **Couche Présentation** : Interface utilisateur, gestion des entrées/sorties
- **Couche Service** : Logique métier, validation des règles, coordination
- **Couche Dépôt** : Accès aux données, stockage et récupération
- **Couche Modèle** : Entités métier, structure des données

### 5.2 Réponses Théoriques

#### Question 1 : Pourquoi la couche Main (présentation) ne doit-elle pas contenir de logique métier ?

La couche présentation ne doit pas contenir de logique métier pour respecter le principe de **séparation des responsabilités** (Single Responsibility Principle). 

**Exemple concret du sujet :** Dans notre application, la validation du salaire brut (doit être > 0) est effectuée dans `EmployeService.inscrireEmploye()`, pas dans `Main.ajouterEmploye()`. Si cette validation était dans la couche présentation, cela créerait les problèmes suivants :

- **Duplication de code** : Si on créait une interface web, il faudrait dupliquer la validation
- **Difficulté de test** : La logique métier serait mélangée avec le code d'interface utilisateur
- **Maintenance complexe** : Changer une règle métier nécessiterait modifier plusieurs couches

#### Question 2 : Différence entre couche service et couche repository

**Couche Repository :**
- Responsable unique : **persistance et accès aux données**
- Opérations basiques : CRUD (Create, Read, Update, Delete)
- Pas de logique métier
- Exemple : `ajouter()`, `listerTous()`, `rechercherParMatricule()`

**Couche Service :**
- Responsable principale : **logique métier et orchestration**
- Contient les validations et règles métier
- Coordonne plusieurs opérations du repository
- Exemple : `inscrireEmploye()` qui valide puis appelle `repository.ajouter()`

**Quand ajouter une vérification dans le service plutôt que dans le repository :**
- **Validation de règles métier** : Exemple : salaire > 0, matricule unique
- **Contraintes complexes** : Exemple : vérifier qu'un département existe avant d'assigner
- **Logique transactionnelle** : Exemple : opérations multiples qui doivent réussir/échouer ensemble

#### Question 3 : Problème des matricules dupliqués

**Que se passerait-il si deux employés avaient le même matricule ?**
- Ambiguïté dans les recherches
- Risque de modifier le mauvais employé
- Incohérence des données
- Violation du principe d'identité unique

**Comment la couche service évite ce problème :**
Dans `EmployeService.inscrireEmploye()`, avant d'ajouter un employé :

```java
// Vérification si le matricule existe déjà
if (repository.rechercherParMatricule(matricule) != null) {
    System.out.println("Erreur : Le matricule '" + matricule + "' existe deja.");
    return;
}
```

Cette vérification :
1. **Prévient la duplication** en vérifiant l'existence avant l'ajout
2. **Centralise la logique** dans la couche service (pas dans repository)
3. **Fournit un message clair** à l'utilisateur
4. **Maintient l'intégrité** des données

## Compilation et Exécution

### Compiler le projet :
```bash
javac -d . model\Employe.java repository\EmployeRepository.java service\EmployeService.java presentation\Main.java
```

### Exécuter l'application :
```bash
java presentation.Main
```

## Structure du Projet

```
Rattrapage Java/
├── model/
│   └── Employe.java
├── repository/
│   └── EmployeRepository.java
├── service/
│   └── EmployeService.java
├── presentation/
│   └── Main.java
└── README.md
```

## Fonnalités Implémentées

✅ **Exercice 1** : Classe Employe avec attributs, constructeur, getters, calculerSalaireNet(), afficher()
✅ **Exercice 2** : Repository avec stockage, ajouter, listerTous, rechercherParMatricule, compter
✅ **Exercice 3** : Service avec logique métier, validations, statistiques
✅ **Exercice 4** : Interface utilisateur avec menu, boucle, saisies, délégation au service
✅ **Exercice 5** : Architecture et réponses théoriques

## Points Forts de l'Architecture

- **Séparation claire des responsabilités**
- **Code maintenable et testable**
- **Respect des principes SOLID**
- **Extensibilité** (facile d'ajouter de nouvelles fonctionnalités)
- **Réutilisabilité** (repository peut être utilisé par différentes interfaces)
