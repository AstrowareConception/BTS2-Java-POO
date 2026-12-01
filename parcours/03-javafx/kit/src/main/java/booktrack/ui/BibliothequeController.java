package booktrack.ui;

import booktrack.model.Livre;
import booktrack.service.Bibliotheque;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.Objects;

/** Squelette d'atelier : compléter progressivement, sans SQL ici. */
public class BibliothequeController {
    @FXML private ListView<Livre> listeLivres;
    @FXML private TextField rechercheField, titreField, auteurField;
    @FXML private CheckBox luCheckBox;
    @FXML private Button modifierButton, supprimerButton;
    @FXML private Label statutLabel;
    private Bibliotheque bibliotheque;
    private final ObservableList<Livre> livresVisibles=FXCollections.observableArrayList();

    @FXML private void initialize() {
        listeLivres.setItems(livresVisibles);
        // TODO atelier 4 : listener de sélection et bindings des boutons.
        // TODO atelier 5 : FilteredList + listener de recherche.
        // bibliotheque n'est pas encore injectée : ne pas l'utiliser ici.
        modifierButton.setDisable(true);
        supprimerButton.setDisable(true);
    }

    public void setBibliotheque(Bibliotheque bibliotheque) {
        this.bibliotheque=Objects.requireNonNull(bibliotheque);
        // TODO : données de démonstration en mémoire, synchronisation.
    }

    @FXML private void ajouterLivre() {
        statutLabel.setText("TODO : créer un Livre valide et actualiser la vue.");
    }
    @FXML private void modifierLivre() {
        statutLabel.setText("TODO : modifier le Livre sélectionné, sans état partiel.");
    }
    @FXML private void supprimerLivre() {
        statutLabel.setText("TODO : confirmer puis retirer l'instance sélectionnée.");
    }
}
