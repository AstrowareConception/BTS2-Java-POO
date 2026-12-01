package booktrack.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivreModificationTest {
    @Test void modifierTousLesChamps() {
        Livre l=new Livre("Dune","Herbert");
        l.modifier(" Solaris "," Lem ",true);
        assertEquals("Solaris",l.getTitre()); assertEquals("Lem",l.getAuteur()); assertTrue(l.isLu());
    }
    @Test void erreurNeChangeRien() {
        Livre l=new Livre("Dune","Herbert");
        assertThrows(IllegalArgumentException.class,()->l.modifier("Solaris","   ",true));
        assertEquals("Dune",l.getTitre()); assertEquals("Herbert",l.getAuteur()); assertFalse(l.isLu());
    }
    @Test void renommerRefuseTitreVide() {
        Livre l=new Livre("Dune","Herbert");
        assertThrows(IllegalArgumentException.class,()->l.renommer(""));
        assertEquals("Dune",l.getTitre());
    }
}
