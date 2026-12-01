package booktrack.repository;
import booktrack.model.Livre;
import java.util.List;
import java.sql.SQLException;

public interface LivreRepository {
    List<Livre> tous() throws SQLException;
    Livre trouver(long id) throws SQLException;
    long creer(Livre livre) throws SQLException;
    boolean mettreAJour(long id, Livre nouveau) throws SQLException;
    boolean supprimer(long id) throws SQLException;
}
