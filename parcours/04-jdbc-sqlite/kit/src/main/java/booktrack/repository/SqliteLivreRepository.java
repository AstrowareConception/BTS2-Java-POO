package booktrack.repository;

import booktrack.model.Livre;
import java.sql.*;
import java.util.List;
import java.util.Objects;

/** Les opérations SQL et le mapping sont à programmer dans les ateliers 2 à 4. */
public final class SqliteLivreRepository implements LivreRepository {
    private final String url;
    public SqliteLivreRepository(String url) {
        this.url=Objects.requireNonNull(url);
    }
    private Connection ouvrirConnexion() throws SQLException {
        Connection c=DriverManager.getConnection(url);
        try (Statement st=c.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
            st.execute("PRAGMA busy_timeout = 3000");
        } catch (SQLException e) {
            try { c.close(); } catch(SQLException fermeture) { e.addSuppressed(fermeture); }
            throw e;
        }
        return c;
    }
    public void initialiser() throws SQLException { throw todo("initialiser"); }
    private Livre mapperLivre(ResultSet rs) throws SQLException { throw todo("mapperLivre"); }
    @Override public List<Livre> tous() throws SQLException { throw todo("tous"); }
    @Override public Livre trouver(long id) throws SQLException { throw todo("trouver"); }
    @Override public long creer(Livre livre) throws SQLException { throw todo("creer"); }
    @Override public boolean mettreAJour(long id,Livre nouveau) throws SQLException { throw todo("mettreAJour"); }
    @Override public boolean supprimer(long id) throws SQLException { throw todo("supprimer"); }
    private UnsupportedOperationException todo(String methode) {
        return new UnsupportedOperationException("TODO JDBC : "+methode);
    }
}
