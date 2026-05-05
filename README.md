# Filiere Manager JEE

**Filiere Manager JEE** est une application web développée en **Java EE (Jakarta EE)** basée sur l'architecture **MVC (Modèle-Vue-Contrôleur)**. Elle permet de gérer des filières universitaires via des opérations CRUD complètes (Création, Lecture, Mise à jour, Suppression).

---

## 🚀 Fonctionnalités

- **Ajouter** une nouvelle filière (Code et Libellé).
- **Lister** toutes les filières existantes (triées par ID).
- **Modifier** les informations d'une filière existante.
- **Supprimer** une filière de la base de données.

---

## 🛠️ Technologies Utilisées

| Catégorie | Technologie |
|---|---|
| **Backend** | Java, Jakarta Servlets, JSP, JSTL |
| **Base de données** | MySQL + JDBC (`mysql-connector-java 8.0.33`) |
| **Build** | Apache Maven |
| **Serveur** | Apache Tomcat |
| **Architecture** | Pattern MVC (DAO, Services, Beans, Servlets, Vues) |

---

## 📁 Architecture du Projet

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       ├── entities/   → Modèle de données (Filiere)
│   │       ├── dao/        → Interface + implémentation JDBC
│   │       ├── service/    → Couche métier (logique de tri)
│   │       ├── servlets/   → Contrôleurs HTTP
│   │       └── beans/      → Liaison Servlets ↔ Vues JSP
│   └── webapp/
│       └── WEB-INF/        → Vues JSP + descripteur web.xml
```

---

## ⚙️ Prérequis

Avant de lancer le projet, assurez-vous d'avoir installé :

- [Java Development Kit (JDK) 8+](https://www.oracle.com/java/technologies/downloads/)
- [Apache Maven](https://maven.apache.org/)
- [Apache Tomcat 10+](https://tomcat.apache.org/) *(recommandé pour `jakarta.servlet`)*
- [MySQL Server](https://dev.mysql.com/downloads/mysql/)

---

## 🗄️ Configuration de la Base de Données

**1. Créer la base de données**

Connectez-vous à votre serveur MySQL et exécutez le script suivant :

```sql
CREATE DATABASE SMI2020;
USE SMI2020;

CREATE TABLE filiere (
    idFiliere INT AUTO_INCREMENT PRIMARY KEY,
    code      VARCHAR(50)  NOT NULL,
    libelle   VARCHAR(100) NOT NULL
);
```

**2. Configurer les identifiants de connexion**

Ouvrez `src/main/java/com/dao/Connexion.java` et adaptez les variables selon votre environnement :

```java
String url      = "jdbc:mysql://localhost:3306/SMI2020";
String user     = "root";              // Remplacez par votre utilisateur MySQL
String password = "votre_mot_de_passe"; // Remplacez par votre mot de passe
```

---

## 🚀 Installation et Exécution

**1. Cloner le projet**

```bash
git clone <url-du-repo>
cd <nom-du-dossier>
```

**2. Compiler avec Maven**

```bash
mvn clean install
```

**3. Déployer sur Tomcat**

- Copiez `target/TP5_EX3p.war` dans le dossier `webapps/` de votre serveur Tomcat.
- *Alternative :* Si vous utilisez **IntelliJ IDEA** ou **Eclipse**, configurez un serveur Tomcat (ou utilisez le plugin SmartTomcat) et lancez le projet directement depuis l'IDE.

**4. Accéder à l'application**

Ouvrez votre navigateur et rendez-vous à l'adresse :

```
http://localhost:8080/TP5_EX3p/Home
```

---

## 📝 Licence

Ce projet a été réalisé dans le cadre de travaux pratiques académiques (`TP5_EX3p`).
