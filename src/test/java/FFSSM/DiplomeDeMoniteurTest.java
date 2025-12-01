package FFSSM;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class DiplomeDeMoniteurTest {

    @Test
    public void testMoniteurSansEmployeur() {
        Plongeur p = new Plongeur("12","A","B",
                "C","000", LocalDate.of(1980,1,1),
                2, GroupeSanguin.BPLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 999);
        assertNull(m.employeurActuel());
    }

    @Test
    public void testNouvelleEmbauche() {
        Plongeur p = new Plongeur("12","A","B",
                "C","000", LocalDate.of(1980,1,1),
                2, GroupeSanguin.BPLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 999);
        Club c = new Club(m, "Club");

        m.nouvelleEmbauche(c, LocalDate.of(2024,1,1));

        assertEquals(c, m.employeurActuel());
    }

    @Test
    public void testEmbauchesSuccessives() {
        Plongeur p = new Plongeur("12","A","B","C","000",
                LocalDate.of(1980,1,1),2, GroupeSanguin.BPLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 999);

        Club c1 = new Club(m, "Club1");
        Club c2 = new Club(m, "Club2");

        m.nouvelleEmbauche(c1, LocalDate.of(2024,1,1));
        m.nouvelleEmbauche(c2, LocalDate.of(2024,6,1));

        Embauche e1 = m.emplois().get(0);
        Embauche e2 = m.emplois().get(1);

        assertTrue(e1.estTerminee());
        assertEquals(LocalDate.of(2024,5,31), e1.getFin());
        assertEquals(c2, m.employeurActuel());
    }
}
