module coopain {
    // 1. Les bibliothèques graphiques
    requires javafx.controls;
    requires javafx.fxml;

    // 2. Les bibliothèques de base de données (ce qui te manquait)
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.sql;
    requires java.naming; // <-- Résout ton erreur "Referenceable"

    // 3. Les autorisations d'ouverture (INDISPENSABLE)
    // On autorise Hibernate à lire les classes dans "modele"
    opens coopain.modele to org.hibernate.orm.core, javafx.base;

    // On autorise JavaFX à lire les contrôleurs pour les boutons
    opens coopain.controleur to javafx.fxml;

    // On autorise le lancement de l'application
    opens coopain to javafx.graphics;

    exports coopain;
}