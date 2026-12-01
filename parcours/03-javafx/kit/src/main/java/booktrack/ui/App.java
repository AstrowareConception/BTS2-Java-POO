package booktrack.ui;

import booktrack.service.Bibliotheque;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Objects;

public class App extends Application {
    @Override public void start(Stage stage) throws Exception {
        var url=Objects.requireNonNull(App.class.getResource("/booktrack/ui/booktrack.fxml"),"Vue FXML introuvable");
        FXMLLoader loader=new FXMLLoader(url);
        var root=loader.<javafx.scene.Parent>load();
        BibliothequeController controller=loader.getController();
        // L'injection a lieu APRES load() : initialize() a déjà été exécuté.
        controller.setBibliotheque(new Bibliotheque());
        Scene scene=new Scene(root,900,560);
        scene.getStylesheets().add(Objects.requireNonNull(App.class.getResource("/booktrack/ui/styles.css")).toExternalForm());
        stage.setTitle("BookTrack V3 — atelier");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
