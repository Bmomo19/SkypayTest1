# Test de Recrutement - Système Bancaire Simple

## Description
Ce projet est une implémentation simple d'un système bancaire en Java qui permet de gérer des comptes bancaires avec les opérations de base : dépôt, retrait et consultation du relevé de compte.

## Structure du Projet

- `src/main/java/org/skypaytest/` : Contient le code source principal
  - `Account.java` : Classe principale implémentant les opérations bancaires
  - `Main.java` : Point d'entrée de l'application (vide pour l'instant)
  - `services/` : Contient les interfaces de service
  - `entities/` : Contient les entités du domaine
  - `enums/` : Contient les énumérations utilisées

- `src/test/java/org/skypaytest/` : Contient les tests unitaires
  - `AccountTest.java` : Tests unitaires pour la classe Account
  - `AcceptanceTest.java` : Tests d'acceptation (à implémenter)

## Comment exécuter les tests

### Tous les tests

```bash
mvn test
```

### Tests unitaires uniquement

```bash
mvn test -Dtest=AccountTest
```

### Tests d'acceptation uniquement

```bash
mvn test -Dtest=AcceptanceTest
```

## Fonctionnalités implémentées

- Dépôt d'argent sur un compte
- Retrait d'argent d'un compte
- Affichage du relevé de compte
- Gestion des erreurs (montants négatifs, solde insuffisant)

## Exemple d'utilisation

```java
// Création d'un compte
Account account = new Account();

// Dépôt d'argent
account.deposit(1000);

// Retrait d'argent
try {
    account.withdraw(500);
} catch (IllegalArgumentException e) {
    System.out.println("Erreur: " + e.getMessage());
}

// Affichage du relevé
account.printStatement();
```

## Règles métier

1. Les dépôts doivent être des montants positifs
2. Les retraits doivent être des montants positifs et ne pas dépasser le solde disponible
3. Le relevé affiche les transactions de la plus récente à la plus ancienne
4. Chaque transaction inclut la date, le montant et le solde après opération

