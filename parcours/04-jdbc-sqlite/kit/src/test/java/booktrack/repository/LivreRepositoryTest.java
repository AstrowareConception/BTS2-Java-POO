package booktrack.repository;

import booktrack.model.Livre;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class LivreRepositoryTest {
    @TempDir Path temp;
    private String url() { return "jdbc:sqlite:" + temp.resolve("livres.db").toAbsolutePath(); }
    private SqliteLivreRepository depot() throws Exception {
        var repo=new SqliteLivreRepository(url()); repo.initialiser(); return repo;
    }
    @Test void baseNeuveVide() throws Exception { assertTrue(depot().tous().isEmpty()); }
    @Test void lireApresReouverture() throws Exception {
        var a=depot(); Livre l=new Livre("L'Étranger","Camus"); l.marquerLu();
        long id=a.creer(l); assertTrue(id>0);
        Livre lu=depot().trouver(id);
        assertNotNull(lu); assertEquals(Long.valueOf(id),lu.getId());
        assertEquals("L'Étranger",lu.getTitre()); assertTrue(lu.isLu());
    }
    @Test void doublonsEtCiblage() throws Exception {
        var r=depot();
        long a=r.creer(new Livre("Dune","Herbert"));
        long b=r.creer(new Livre("Dune","Herbert"));
        assertNotEquals(a,b);
        assertEquals(Long.valueOf(b),r.tous().get(0).getId());
        Livre nouveau=new Livre("Solaris","Lem"); nouveau.marquerLu();
        assertTrue(r.mettreAJour(b,nouveau));
        assertEquals("Dune",r.trouver(a).getTitre()); assertEquals("Solaris",r.trouver(b).getTitre());
        assertTrue(r.trouver(b).isLu());
        assertTrue(r.supprimer(b)); assertNull(r.trouver(b)); assertNotNull(r.trouver(a));
        assertFalse(r.supprimer(b));
    }
    @Test void titreResteUneValeur() throws Exception {
        var r=depot();
        String titre="Titre'; --";
        long id=r.creer(new Livre(titre,"Auteur"));
        assertEquals(titre,r.trouver(id).getTitre()); assertEquals(1,r.tous().size());
    }
    @Test void idAbsent() throws Exception {
        var r=depot();
        assertNull(r.trouver(999)); assertFalse(r.mettreAJour(999,new Livre("Dune","Herbert")));
        assertFalse(r.supprimer(999));
    }
}
