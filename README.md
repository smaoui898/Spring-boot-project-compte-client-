# Système de Gestion Bancaire (Spring Boot)

Ce projet est une application web de gestion bancaire développée avec Spring Boot. Elle permet de gérer un catalogue de clients et leurs comptes bancaires associés à travers une interface moderne et réactive.

## Fonctionnalités Principales

### Gestion des Clients (CRUD)
*   Enregistrement de nouveaux clients (CIN, Nom, Prénom).
*   Consultation de la liste complète des clients.
*   Modification des informations des clients existants.
*   Suppression sécurisée des clients via AJAX.

### Gestion des Comptes
*   Ouverture de comptes bancaires pour les clients existants.
*   Suivi des soldes et association avec les propriétaires (Relation Many-to-One).
*   Fermeture de comptes avec mise à jour dynamique de l'interface.

### Expérience Utilisateur Avancée
*   **Auto-complétion** : Recherche dynamique des clients par nom ou CIN lors de la création d'un compte (jQuery UI).
*   **Actions AJAX** : Suppressions de lignes sans rechargement de page pour une navigation fluide.
*   **Confirmations Sweet Alert** : Dialogues de confirmation sécurisés et retours visuels élégants pour les opérations critiques.
*   **Design Responsive** : Interface construite avec Bootstrap 5.3, adaptée à tous les types d'écrans.

## Technologies Utilisées

### Backend
*   **Java 17+**
*   **Spring Boot 3.3.0**
*   **Spring Data JPA** (Hibernate)
*   **H2 Database** (Base de données en mémoire pour le développement)

### Frontend
*   **Thymeleaf** (Moteur de template)
*   **Bootstrap 5.3** (Styling)
*   **jQuery 3.7.0** (Logique client)
*   **jQuery UI** (Autocomplete)
*   **Sweet Alert** (Modales et notifications)

## Installation et Démarrage

### Prérequis
*   JDK 17 ou supérieur.
*   Maven 3.6+.

### Étapes d'installation
1.  Cloner le dépôt :
    ```bash
    git clone [url-du-depot]
    ```
2.  Accéder au répertoire du projet :
    ```bash
    cd Spring-boot-project-compte-client-
    ```
3.  Compiler le projet :
    ```bash
    mvn clean install
    ```
4.  Lancer l'application :
    ```bash
    mvn spring-boot:run
    ```

L'application sera accessible à l'adresse suivante : `http://localhost:8081`

## Configuration de la Base de Données
Par défaut, l'application utilise une base de données H2 en mémoire. La configuration est située dans `src/main/resources/application.properties`.
Pour utiliser MySQL, décommentez les lignes correspondantes dans le fichier de configuration et assurez-vous que votre serveur MySQL est actif.

## Architecture du Projet
Le projet suit une architecture multicouche standard :
*   `tn.enis.entity` : Modèles de données (JPA).
*   `tn.enis.dao` : Interfaces de persistance (Spring Data).
*   `tn.enis.service` : Logique métier et transactions.
*   `tn.enis.controller` : Gestion des requêtes HTTP et navigation.
*   `tn.enis.dto` : Objets de transfert de données pour l'autocomplete.
