# Application d'Analyse de Sentiments

## Description

Cette application est une API REST développée avec **Spring Boot** permettant aux utilisateurs de partager leurs avis ou leurs sentiments sur un sujet, un produit ou un service.

L'application permet de gérer les utilisateurs ainsi que leurs sentiments grâce à des opérations CRUD (Créer, Lire, Modifier et Supprimer).

Les données sont stockées dans une base de données **MySQL/MariaDB** et les API peuvent être testées avec **Postman** ou consommées par une application mobile Flutter ou une application web.

---

## Fonctionnalités

### Gestion des utilisateurs

- Créer un utilisateur
- Consulter tous les utilisateurs
- Consulter un utilisateur par son identifiant
- Modifier un utilisateur
- Supprimer un utilisateur

### Gestion des sentiments

- Ajouter un sentiment
- Consulter tous les sentiments
- Consulter un sentiment par son identifiant
- Modifier un sentiment
- Supprimer un sentiment

Chaque sentiment est associé à un utilisateur.

---

## Architecture du projet

```
Client (Postman / Flutter)
        │
        ▼
Controller
        │
        ▼
Service
        │
        ▼
Repository
        │
        ▼
MySQL / MariaDB
```

---

## Technologies utilisées

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL / MariaDB
- Maven
- Postman
- Git
- GitHub

---

## Structure du projet

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── exception
 └── configuration
```

---

## Base de données

### Table Users

| Champ | Type |
|---------|----------|
| id | INT |
| nom | VARCHAR |
| email | VARCHAR |
| telephone | VARCHAR |
| age | INT |

### Table Sentiment

| Champ | Type |
|---------|----------|
| id | INT |
| texte | VARCHAR |
| type | VARCHAR |
| user_id | INT |

---

## API REST

### Utilisateurs

| Méthode | Endpoint | Description |
|----------|----------|-------------|
| POST | /api/users | Créer un utilisateur |
| GET | /api/users | Liste des utilisateurs |
| GET | /api/users/{id} | Rechercher un utilisateur |
| PUT | /api/users/{id} | Modifier un utilisateur |
| DELETE | /api/users/{id} | Supprimer un utilisateur |

---

### Sentiments

| Méthode | Endpoint | Description |
|----------|----------|-------------|
| POST | /api/sentiment | Ajouter un sentiment |
| GET | /api/sentiment | Liste des sentiments |
| GET | /api/sentiment/{id} | Rechercher un sentiment |
| PUT | /api/sentiment/{id} | Modifier un sentiment |
| DELETE | /api/sentiment/{id} | Supprimer un sentiment |

---

## Installation

### 1. Cloner le projet

```bash
git clone https://github.com/votre-utilisateur/nom-du-projet.git
```

### 2. Accéder au projet

```bash
cd nom-du-projet
```

### 3. Configurer la base de données

Créer une base de données :

```sql
CREATE DATABASE sa_db;
```

Configurer ensuite le fichier `application.properties` :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/sa_db
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4. Lancer le projet

```bash
mvn spring-boot:run
```

L'application sera disponible sur :

```
http://localhost:8080/api
```

---

## Exemple de réponse JSON

```json
{
    "id": 1,
    "texte": "Cette application est très utile.",
    "type": "Positif"
}
```

---

## Améliorations futures

- Authentification avec JWT
- Gestion des rôles (Administrateur / Utilisateur)
- Documentation avec Swagger/OpenAPI
- Validation des données
- Pagination des résultats
- Recherche par mot-clé
- Déploiement sur un serveur cloud
- Intégration avec une application Flutter

---

## Auteur

**Christ Amien**

Développeur Java | Spring Boot | Flutter | MySQL

---