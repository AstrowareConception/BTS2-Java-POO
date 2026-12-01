package booktrack.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivreTest {
    @Test void nouveauLivreNonLu() { assertFalse(new Livre("Dune","Herbert").isLu()); }
    @Test void changerEtat() {
        Livre livre = new Livre("Dune","Herbert");
        livre.marquerLu(); assertTrue(livre.isLu());
        livre.marquerNonLu(); assertFalse(livre.isLu());
    }
    @Test void titreBlancRefuse() { assertThrows(IllegalArgumentException.class, () -> new Livre("  ","Herbert")); }
    @Test void auteurNullRefuse() { assertThrows(IllegalArgumentException.class, () -> new Livre("Dune",null)); }
    @Test void normaliseLesTextes() {
        Livre livre = new Livre("  Dune  ","  Herbert ");
        assertEquals("Dune",livre.getTitre());
        assertEquals("Herbert",livre.getAuteur());
    }
}
