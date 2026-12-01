package booktrack.service;
import booktrack.model.Livre;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BibliothequeTest {
    @Test void vide() { assertEquals(0,new Bibliotheque().nombreDeLivres()); }
    @Test void ajouterNullRefuse() { assertThrows(IllegalArgumentException.class, () -> new Bibliotheque().ajouter(null)); }
    @Test void memeInstanceRefusee() {
        Bibliotheque b=new Bibliotheque(); Livre l=new Livre("Dune","Herbert"); b.ajouter(l);
        assertThrows(IllegalArgumentException.class, () -> b.ajouter(l));
        assertEquals(1,b.nombreDeLivres());
    }
    @Test void doublonsDeTitreAcceptes() {
        Bibliotheque b=new Bibliotheque();
        Livre a=new Livre("Dune","Herbert"), c=new Livre("Dune","Herbert");
        b.ajouter(a); b.ajouter(c); assertEquals(2,b.nombreDeLivres());
        assertSame(a,b.trouverParTitre("dune"));
        assertTrue(b.retirerParTitre("DUNE")); assertSame(c,b.trouverParTitre("Dune"));
    }
    @Test void absentSansPanne() {
        Bibliotheque b=new Bibliotheque(); b.ajouter(new Livre("Dune","Herbert"));
        assertNull(b.trouverParTitre("Solaris")); assertFalse(b.retirerParTitre("Solaris"));
        assertEquals(1,b.nombreDeLivres());
    }
    @Test void listeProtegee() {
        Bibliotheque b=new Bibliotheque(); b.ajouter(new Livre("Dune","Herbert"));
        assertThrows(UnsupportedOperationException.class, () -> b.getLivres().clear());
        assertEquals(1,b.nombreDeLivres());
    }
    @Test void compteurSuitLEtat() {
        Bibliotheque b=new Bibliotheque(); Livre l=new Livre("Dune","Herbert"); b.ajouter(l);
        assertEquals(0,b.compterLivresLus()); l.marquerLu(); assertEquals(1,b.compterLivresLus());
    }
}
