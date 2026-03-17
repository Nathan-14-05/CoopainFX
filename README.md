# CoopainFX - Gestion de Tournées d'Insémination

Prototype d'application JavaFX pour la coopérative **Coopain**, permettant de gérer les tournées des techniciens et de calculer le chiffre d'affaires des prestations en temps réel.

## 🚀 Fonctionnalités
- **Persistance des données** : Utilisation d'Hibernate (ORM) pour lier l'application à une base de données MySQL.
- **Interface Graphique** : IHM fluide réalisée avec JavaFX et FXML.
- **Calcul en temps réel** : Mise à jour automatique du chiffre d'affaires de la tournée lors de l'ajout d'actes.
- **Historique** : Suivi visuel des prestations ajoutées durant la session.
- **Tests Unitaires** : Validation de la logique métier avec JUnit 5 (approche TDD).

## 🛠️ Stack Technique
- **Langage** : Java 17+
- **Interface** : JavaFX 21
- **ORM** : Hibernate 6 (Jakarta Persistence)
- **Base de données** : MySQL (via Laragon / XAMPP)
- **Gestionnaire de dépendances** : Maven
- **Tests** : JUnit 5

## 📋 Prérequis
Avant de lancer l'application, assurez-vous d'avoir :
1. Un serveur MySQL actif (ex: Laragon).
2. Une base de données nommée `coopain`.
3. Exécuté le script SQL fourni pour créer la table `TypePrestation` et insérer les données de test.

## ⚙️ Configuration
Le fichier de configuration de la base de données se trouve dans :
`src/main/resources/hibernate.cfg.xml`

Vérifiez les identifiants de connexion (par défaut : `root` / sans mot de passe).

## 🏃 Lancement
Pour exécuter le projet :
1. Importez le projet dans IntelliJ IDEA en tant que projet Maven.
2. Lancez la classe `coopain.Launcher`.

## 🧪 Tests
Pour vérifier la conformité des calculs métiers, exécutez les tests unitaires :
```bash
mvn test
