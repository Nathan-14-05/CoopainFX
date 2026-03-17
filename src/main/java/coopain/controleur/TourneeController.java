package coopain.controleur;

import coopain.modele.*;
import coopain.util.HibernateUtil;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.hibernate.Session;
import java.util.List;

public class TourneeController {
    @FXML private ComboBox<TypePrestation> comboPrestations;
    @FXML private TextField txtNbActes;
    @FXML private Label lblTotal;
    @FXML private Label lblMessage;
    @FXML private TextArea txtHistorique; // Le nom doit être exactement le fx:id du fichier FXML !

    private GestionTournee gestionTournee;
    private Visite visiteCourante;

    @FXML
    public void initialize() {
        // Initialisation de la logique métier
        gestionTournee = new GestionTournee(new Tournee());
        visiteCourante = new Visite();
        gestionTournee.ajouterVisite(visiteCourante);

        // Chargement des données depuis MySQL via HIBERNATE
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<TypePrestation> liste = session.createQuery("from TypePrestation", TypePrestation.class).list();
            comboPrestations.setItems(FXCollections.observableArrayList(liste));
            if (!liste.isEmpty()) comboPrestations.getSelectionModel().selectFirst();
        } catch (Exception e) {
            lblMessage.setText("Erreur BDD : Vérifiez que MySQL est lancé.");
        }
    }

    @FXML
    public void handleAjouterActe() {
        lblMessage.setText("");
        try {
            int nbActes = Integer.parseInt(txtNbActes.getText());
            TypePrestation typeSelectionne = comboPrestations.getValue();

            if (typeSelectionne != null && nbActes > 0) {

                // Ajout d'une ligne d'historique dans l'interface graphique
                txtHistorique.appendText("- " + nbActes + "x " + typeSelectionne.getLibelle() + "\n");

                // Ajout dans la logique métier
                visiteCourante.ajouterPrestationVisite(typeSelectionne, nbActes);

                // Actualisation de l'affichage
                lblTotal.setText("CA Total de la tournée : " + gestionTournee.CATournee() + " €");
            } else {
                lblMessage.setText("Veuillez saisir des données valides.");
            }
        } catch (NumberFormatException ex) {
            lblMessage.setText("Le nombre d'actes doit être un entier.");
        }
    }

    @FXML
    public void handleNouvelleTournee() {
        // 1. RÉINITIALISATION MÉTIER (On repart de zéro en mémoire)
        // On crée une nouvelle tournée vide
        this.gestionTournee = new GestionTournee(new Tournee());
        // On crée une nouvelle visite vierge
        this.visiteCourante = new Visite();
        // On n'oublie pas de lier la visite à la nouvelle gestion de tournée
        this.gestionTournee.ajouterVisite(visiteCourante);

        // 2. RÉINITIALISATION GRAPHIQUE (On nettoie l'écran)
        txtHistorique.clear();               // Vide la zone de texte
        lblTotal.setText("CA Total de la tournée : 0.0 €"); // Remet le compteur à 0
        lblMessage.setText("");              // Efface les messages d'erreur/succès
        txtNbActes.setText("1");             // Remet le nombre d'actes par défaut

        // Facultatif : on remet la sélection sur le premier type de prestation
        if (!comboPrestations.getItems().isEmpty()) {
            comboPrestations.getSelectionModel().selectFirst();
        }

        System.out.println("Nouvelle tournée initialisée !");
    }
}